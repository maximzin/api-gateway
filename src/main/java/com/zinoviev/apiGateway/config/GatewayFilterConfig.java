package com.zinoviev.apiGateway.config;

import com.zinoviev.apiGateway.filter.UserLoginHeaderFilter;
import org.springframework.cloud.gateway.server.mvc.filter.FilterSupplier;
import org.springframework.cloud.gateway.server.mvc.filter.SimpleFilterSupplier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayFilterConfig {

    @Bean
    public FilterSupplier userLoginHeaderFilterSupplier() {
        return new SimpleFilterSupplier(UserLoginHeaderFilter.class);
    }
}