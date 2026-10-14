package com.acme.finance.leasing.remeasurement.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementTargetMinimumRangeRule(double min, double max) implements RemeasurementTargetRule {
    @Override
    public List<String> check(RemeasurementTarget item) {
        double value = item.getMinimum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("minimum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
