package com.acme.finance.leasing.remeasurement.baseline;

import java.util.ArrayList;
import java.util.List;

public record TieredRemeasurementAdjustmentRequiredNameRule(
        String message) implements TieredRemeasurementAdjustmentRule {
    @Override
    public List<String> check(TieredRemeasurementAdjustment item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
