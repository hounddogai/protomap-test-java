package com.acme.finance.fpna.headcountplan.preference;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanPreferenceCeilingRangeRule(double min, double max) implements HeadcountPlanPreferenceRule {
    @Override
    public List<String> check(HeadcountPlanPreference item) {
        double value = item.getCeiling();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ceiling %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
