package com.acme.finance.leasing.remeasurement.baseline;

import java.util.ArrayList;
import java.util.List;

public record TieredRemeasurementAdjustmentBookingDateRangeRule(
        int min,
        int max) implements TieredRemeasurementAdjustmentRule {
    @Override
    public List<String> check(TieredRemeasurementAdjustment item) {
        int value = item.getBookingDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("booking date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
