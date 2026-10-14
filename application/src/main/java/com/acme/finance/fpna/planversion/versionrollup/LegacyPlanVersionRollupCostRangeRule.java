package com.acme.finance.fpna.planversion.versionrollup;

import java.util.ArrayList;
import java.util.List;

public record LegacyPlanVersionRollupCostRangeRule(double min, double max) implements LegacyPlanVersionRollupRule {
    @Override
    public List<String> check(LegacyPlanVersionRollup item) {
        double value = item.getCost();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("cost %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("cost %s is above %s", value, max));
        }
        return problems;
    }
}
