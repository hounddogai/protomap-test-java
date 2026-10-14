package com.acme.finance.regreport.validation.budget;

import java.util.ArrayList;
import java.util.List;

public record WeightedValidationCheckpointRequiredCodeRule(String message) implements WeightedValidationCheckpointRule {
    @Override
    public List<String> check(WeightedValidationCheckpoint item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
