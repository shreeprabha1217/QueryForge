package com.queryforge.graphql;

import org.springframework.stereotype.Controller;

import com.queryforge.services.QueryService;
import com.queryforge.services.UserService;

@Controller 
public class QueryGraphQLController {
    private final QueryService queryService;
    private final UserService userService;

    public QueryGraphQLController(
            QueryService queryService,
            UserService userService) {
        this.queryService = queryService;
        this.userService = userService;
    }
}
