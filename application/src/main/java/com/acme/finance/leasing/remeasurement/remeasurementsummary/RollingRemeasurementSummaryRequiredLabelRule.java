package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import java.util.ArrayList;
import java.util.List;

public record RollingRemeasurementSummaryRequiredLabelRule(String message) implements RollingRemeasurementSummaryRule {
    @Override
    public List<String> check(RollingRemeasurementSummary item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
