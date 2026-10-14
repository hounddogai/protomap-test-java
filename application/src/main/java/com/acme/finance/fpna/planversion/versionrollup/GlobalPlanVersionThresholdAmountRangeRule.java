package com.acme.finance.fpna.planversion.versionrollup;

import java.util.ArrayList;
import java.util.List;

public record GlobalPlanVersionThresholdAmountRangeRule(
        double min,
        double max) implements GlobalPlanVersionThresholdRule {
    @Override
    public List<String> check(GlobalPlanVersionThreshold item) {
        double value = item.getAmount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("amount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("amount %s is above %s", value, max));
        }
        return problems;
    }
}
