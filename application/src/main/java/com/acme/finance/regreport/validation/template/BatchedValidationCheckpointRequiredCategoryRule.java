package com.acme.finance.regreport.validation.template;

import java.util.ArrayList;
import java.util.List;

public record BatchedValidationCheckpointRequiredCategoryRule(
        String message) implements BatchedValidationCheckpointRule {
    @Override
    public List<String> check(BatchedValidationCheckpoint item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
