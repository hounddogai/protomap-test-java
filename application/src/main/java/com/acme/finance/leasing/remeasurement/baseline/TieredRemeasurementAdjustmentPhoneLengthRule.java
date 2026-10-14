package com.acme.finance.leasing.remeasurement.baseline;

import java.util.ArrayList;
import java.util.List;

public record TieredRemeasurementAdjustmentPhoneLengthRule(int maxLength) implements TieredRemeasurementAdjustmentRule {
    @Override
    public List<String> check(TieredRemeasurementAdjustment item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
