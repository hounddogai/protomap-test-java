package com.acme.finance.fpna.headcountplan.forecast;

import java.util.ArrayList;
import java.util.List;

public record DefaultHeadcountPlanPreferenceRetriesRangeRule(
        int min,
        int max) implements DefaultHeadcountPlanPreferenceRule {
    @Override
    public List<String> check(DefaultHeadcountPlanPreference item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
