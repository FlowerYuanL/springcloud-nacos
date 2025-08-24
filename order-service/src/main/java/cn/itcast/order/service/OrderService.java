package cn.itcast.order.service;

import cn.itcast.order.mapper.OrderMapper;
import cn.itcast.order.pojo.Order;
import cn.itcast.order.pojo.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


@Slf4j
@Service
public class OrderService {

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private RestTemplate restTemplate;

    public Order queryOrderById(Long orderId) {
        // 1.查询订单
        Order order = orderMapper.findById(orderId);
        // 2.查询用户信息
        // 2.1 获取用户信息地址
        String url = "http://userservice/user/" + order.getUserId();
        log.debug("获取查询用户信息地址:{}",url);
        User user = restTemplate.getForObject(url, User.class);
        // 3.将User信息封装到order中
        order.setUser(user);
        // 4.返回
        return order;
    }
}
