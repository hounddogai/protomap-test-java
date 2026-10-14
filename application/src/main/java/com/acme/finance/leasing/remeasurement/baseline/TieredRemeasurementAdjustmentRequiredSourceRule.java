package com.acme.finance.leasing.remeasurement.baseline;

import java.util.ArrayList;
import java.util.List;

public record TieredRemeasurementAdjustmentRequiredSourceRule(
        String message) implements TieredRemeasurementAdjustmentRule {
    @Override
    public List<String> check(TieredRemeasurementAdjustment item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
