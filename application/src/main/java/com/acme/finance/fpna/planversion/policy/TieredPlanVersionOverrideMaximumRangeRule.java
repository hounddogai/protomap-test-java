package com.acme.finance.fpna.planversion.policy;

import java.util.ArrayList;
import java.util.List;

public record TieredPlanVersionOverrideMaximumRangeRule(
        double min,
        double max) implements TieredPlanVersionOverrideRule {
    @Override
    public List<String> check(TieredPlanVersionOverride item) {
        double value = item.getMaximum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("maximum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("maximum %s is above %s", value, max));
        }
        return problems;
    }
}
