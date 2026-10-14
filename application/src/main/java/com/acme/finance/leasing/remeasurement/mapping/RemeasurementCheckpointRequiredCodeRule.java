package com.acme.finance.leasing.remeasurement.mapping;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementCheckpointRequiredCodeRule(String message) implements RemeasurementCheckpointRule {
    @Override
    public List<String> check(RemeasurementCheckpoint item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
