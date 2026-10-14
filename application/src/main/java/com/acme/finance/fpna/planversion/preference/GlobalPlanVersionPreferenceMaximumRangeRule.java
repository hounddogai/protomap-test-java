package com.acme.finance.fpna.planversion.preference;

import java.util.ArrayList;
import java.util.List;

public record GlobalPlanVersionPreferenceMaximumRangeRule(
        double min,
        double max) implements GlobalPlanVersionPreferenceRule {
    @Override
    public List<String> check(GlobalPlanVersionPreference item) {
        double value = item.getMaximum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("maximum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
