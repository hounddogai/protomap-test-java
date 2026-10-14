package com.acme.finance.fpna.planversion.allocation;

import java.util.ArrayList;
import java.util.List;

public record WeightedPlanVersionTierAttemptsRangeRule(int min, int max) implements WeightedPlanVersionTierRule {
    @Override
    public List<String> check(WeightedPlanVersionTier item) {
        int value = item.getAttempts();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("attempts %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("attempts %s is above %s", value, max));
        }
        return problems;
    }
}
