package com.zinoviev.apiGateway.filter;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.servlet.function.HandlerFilterFunction;
import org.springframework.web.servlet.function.ServerRequest;
import org.springframework.web.servlet.function.ServerResponse;

public final class UserLoginHeaderFilter {

    public static HandlerFilterFunction<ServerResponse, ServerResponse> userLoginHeader() {

        return (request, next) -> {

            Authentication authentication =
                    SecurityContextHolder.getContext()
                            .getAuthentication();

            if (authentication instanceof JwtAuthenticationToken jwt) {

                ServerRequest modifiedRequest =
                        ServerRequest.from(request)
                                .header(
                                        "X-User-Login",
                                        jwt.getName()
                                )
                                .build();

                return next.handle(modifiedRequest);
            }

            return next.handle(request);
        };
    }

    private UserLoginHeaderFilter() {
    }
}