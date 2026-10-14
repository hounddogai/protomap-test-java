package com.acme.finance.leasing.remeasurement.quota;

import java.util.ArrayList;
import java.util.List;

public record RollingRemeasurementPlanRequiredCodeRule(String message) implements RollingRemeasurementPlanRule {
    @Override
    public List<String> check(RollingRemeasurementPlan item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
