package com.acme.finance.regreport.validation.budget;

import java.util.ArrayList;
import java.util.List;

public record WeightedValidationCheckpointCodeLengthRule(int maxLength) implements WeightedValidationCheckpointRule {
    @Override
    public List<String> check(WeightedValidationCheckpoint item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
