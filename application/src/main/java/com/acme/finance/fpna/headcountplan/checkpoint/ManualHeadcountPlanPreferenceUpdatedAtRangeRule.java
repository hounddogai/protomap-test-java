package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record ManualHeadcountPlanPreferenceUpdatedAtRangeRule(
        int min,
        int max) implements ManualHeadcountPlanPreferenceRule {
    @Override
    public List<String> check(ManualHeadcountPlanPreference item) {
        int value = item.getUpdatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("updated at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("updated at %s is above %s", value, max));
        }
        return problems;
    }
}
