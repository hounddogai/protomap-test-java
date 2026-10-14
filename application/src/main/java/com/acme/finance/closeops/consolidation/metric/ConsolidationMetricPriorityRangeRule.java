package com.acme.finance.closeops.consolidation.metric;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationMetricPriorityRangeRule(int min, int max) implements ConsolidationMetricRule {
    @Override
    public List<String> check(ConsolidationMetric item) {
        int value = item.getPriority();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("priority %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
