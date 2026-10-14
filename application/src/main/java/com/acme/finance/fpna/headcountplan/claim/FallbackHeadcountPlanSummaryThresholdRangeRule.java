package com.acme.finance.fpna.headcountplan.claim;

import java.util.ArrayList;
import java.util.List;

public record FallbackHeadcountPlanSummaryThresholdRangeRule(
        double min,
        double max) implements FallbackHeadcountPlanSummaryRule {
    @Override
    public List<String> check(FallbackHeadcountPlanSummary item) {
        double value = item.getThreshold();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("threshold %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("threshold %s is above %s", value, max));
        }
        return problems;
    }
}
