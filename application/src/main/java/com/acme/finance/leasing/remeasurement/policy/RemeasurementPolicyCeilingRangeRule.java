package com.acme.finance.leasing.remeasurement.policy;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementPolicyCeilingRangeRule(double min, double max) implements RemeasurementPolicyRule {
    @Override
    public List<String> check(RemeasurementPolicy item) {
        double value = item.getCeiling();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ceiling %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
