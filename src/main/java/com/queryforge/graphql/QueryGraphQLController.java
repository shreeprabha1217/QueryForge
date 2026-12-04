package com.queryforge.graphql;

import java.util.UUID;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.queryforge.dto.CreateQueryInput;
import com.queryforge.dto.CreateQueryRequest;
import com.queryforge.entities.Query;
import com.queryforge.services.QueryService;
import com.queryforge.services.UserService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import com.queryforge.entities.User;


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

@QueryMapping 
public Mono<Query> queryById(@Argument UUID id){
    return queryService.getQueryById(id);
}
@QueryMapping 
public Flux<Query> queriesByUser(@Argument UUID userId){
    return queryService.getQueriesByUserId(userId);
}
@MutationMapping
public Mono<Query> createQuery(
        @Argument UUID userId,
        @Argument("input") CreateQueryInput input) {

    CreateQueryRequest request = new CreateQueryRequest(
        input.queryName(),
        input.queryText()
    );

    return queryService.createQuery(request, userId);
}
@SchemaMapping(typeName = "QueryRecord", field = "user")
public Mono<User> user(Query query) {
    return userService.getUserById(query.getUserId());
}
}
