package com.acme.finance.leasing.remeasurement.policy;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementPolicyPriorityRangeRule(int min, int max) implements RemeasurementPolicyRule {
    @Override
    public List<String> check(RemeasurementPolicy item) {
        int value = item.getPriority();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("priority %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
