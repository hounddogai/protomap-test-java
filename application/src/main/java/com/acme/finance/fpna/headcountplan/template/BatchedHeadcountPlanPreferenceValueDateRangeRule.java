package com.acme.finance.fpna.headcountplan.template;

import java.util.ArrayList;
import java.util.List;

public record BatchedHeadcountPlanPreferenceValueDateRangeRule(
        int min,
        int max) implements BatchedHeadcountPlanPreferenceRule {
    @Override
    public List<String> check(BatchedHeadcountPlanPreference item) {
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
