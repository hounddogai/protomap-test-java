package com.acme.finance.fpna.headcountplan.forecast;

import java.util.ArrayList;
import java.util.List;

public record DefaultHeadcountPlanPreferenceRequiredNameRule(
        String message) implements DefaultHeadcountPlanPreferenceRule {
    @Override
    public List<String> check(DefaultHeadcountPlanPreference item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
