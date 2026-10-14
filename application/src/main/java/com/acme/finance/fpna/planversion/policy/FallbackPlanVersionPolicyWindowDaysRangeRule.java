package com.acme.finance.fpna.planversion.policy;

import java.util.ArrayList;
import java.util.List;

public record FallbackPlanVersionPolicyWindowDaysRangeRule(int min, int max) implements FallbackPlanVersionPolicyRule {
    @Override
    public List<String> check(FallbackPlanVersionPolicy item) {
        int value = item.getWindowDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("window days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("window days %s is above %s", value, max));
        }
        return problems;
    }
}
