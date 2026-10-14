package com.acme.finance.leasing.remeasurement.allocation;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementAssignmentRequiredCodeRule(String message) implements RemeasurementAssignmentRule {
    @Override
    public List<String> check(RemeasurementAssignment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
