package com.acme.finance.fpna.headcountplan.template;

import java.util.ArrayList;
import java.util.List;

public record LenientHeadcountPlanOverrideRetriesRangeRule(
        int min,
        int max) implements LenientHeadcountPlanOverrideRule {
    @Override
    public List<String> check(LenientHeadcountPlanOverride item) {
        int value = item.getRetries();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("retries %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("retries %s is above %s", value, max));
        }
        return problems;
    }
}
