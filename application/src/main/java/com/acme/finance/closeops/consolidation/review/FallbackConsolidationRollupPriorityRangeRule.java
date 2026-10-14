package com.acme.finance.closeops.consolidation.review;

import java.util.ArrayList;
import java.util.List;

public record FallbackConsolidationRollupPriorityRangeRule(
        int min,
        int max) implements FallbackConsolidationRollupRule {
    @Override
    public List<String> check(FallbackConsolidationRollup item) {
        int value = item.getPriority();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("priority %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("priority %s is above %s", value, max));
        }
        return problems;
    }
}
