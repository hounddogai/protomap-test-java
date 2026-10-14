package com.acme.finance.fpna.variance.profile;

import java.util.ArrayList;
import java.util.List;

public record PendingVariancePolicyDurationMinutesRangeRule(int min, int max) implements PendingVariancePolicyRule {
    @Override
    public List<String> check(PendingVariancePolicy item) {
        int value = item.getDurationMinutes();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("duration minutes %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("duration minutes %s is above %s", value, max));
        }
        return problems;
    }
}
