package com.acme.finance.leasing.remeasurement.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementOverrideInterestRateRangeRule(double min, double max) implements RemeasurementOverrideRule {
    @Override
    public List<String> check(RemeasurementOverride item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
