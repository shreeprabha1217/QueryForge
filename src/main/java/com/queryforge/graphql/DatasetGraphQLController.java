package com.queryforge.graphql;

import java.util.UUID;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import com.queryforge.dto.CreateDatasetRequest;
import com.queryforge.dto.UpdateDatasetRequest;
import com.queryforge.entities.Dataset;
import com.queryforge.entities.User;
import com.queryforge.services.DataSetService;
import com.queryforge.services.UserService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Controller
public class DatasetGraphQLController {

    private final DataSetService dataSetService;
    private final UserService userService;

    public DatasetGraphQLController(
            DataSetService dataSetService,
            UserService userService) {
        this.dataSetService = dataSetService;
        this.userService = userService;
    }

    @QueryMapping
    public Mono<Dataset> datasetById(@Argument UUID id) {
        return dataSetService.getDatasetById(id);
    }

    @QueryMapping
    public Flux<Dataset> allDatasets() {
        return dataSetService.getAllDatasets();
    }

    @QueryMapping
    public Flux<Dataset> datasetsByUser(@Argument UUID userId) {
        return dataSetService.getDatasetsByUserId(userId);
    }

    @MutationMapping
    public Mono<Dataset> createDataset(
            @Argument UUID userId,
            @Argument CreateDatasetRequest input) {
        return dataSetService.createDataset(input, userId);
    }

    @MutationMapping
    public Mono<Dataset> updateDataset(
            @Argument UUID id,
            @Argument UpdateDatasetRequest input) {
        if (input.name() == null && input.description() == null
                && input.sourceType() == null && input.status() == null) {
            return Mono.error(
                    new IllegalArgumentException("At least one field must be provided")
            );
        }
        return dataSetService.updateDataset(id, input);
    }

    @MutationMapping
    public Mono<Dataset> archiveDataset(@Argument UUID id) {
        return dataSetService.archiveDataset(id);
    }

    @MutationMapping
    public Mono<Dataset> deleteDataset(@Argument UUID id) {
        return dataSetService.deleteDataset(id);
    }

    @SchemaMapping(typeName = "Dataset", field = "createdBy")
    public Mono<User> createdBy(Dataset dataset) {
        return userService.getUserById(dataset.getCreatedBy());
    }
}
