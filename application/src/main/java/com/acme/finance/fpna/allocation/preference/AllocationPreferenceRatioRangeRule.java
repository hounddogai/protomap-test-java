package com.acme.finance.fpna.allocation.preference;

import java.util.ArrayList;
import java.util.List;

public record AllocationPreferenceRatioRangeRule(double min, double max) implements AllocationPreferenceRule {
    @Override
    public List<String> check(AllocationPreference item) {
        double value = item.getRatio();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ratio %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
