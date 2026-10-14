package com.acme.finance.fpna.planversion.tier;

import java.util.ArrayList;
import java.util.List;

public record TieredPlanVersionRuleBatchSizeRangeRule(int min, int max) implements TieredPlanVersionRuleRule {
    @Override
    public List<String> check(TieredPlanVersionRule item) {
        int value = item.getBatchSize();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("batch size %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("batch size %s is above %s", value, max));
        }
        return problems;
    }
}
