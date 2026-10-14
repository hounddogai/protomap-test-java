package com.acme.finance.fpna.headcountplan.forecast;

import java.util.ArrayList;
import java.util.List;

public record DefaultHeadcountPlanPreferenceValueDateRangeRule(
        int min,
        int max) implements DefaultHeadcountPlanPreferenceRule {
    @Override
    public List<String> check(DefaultHeadcountPlanPreference item) {
        int value = item.getValueDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("value date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("value date %s is above %s", value, max));
        }
        return problems;
    }
}
