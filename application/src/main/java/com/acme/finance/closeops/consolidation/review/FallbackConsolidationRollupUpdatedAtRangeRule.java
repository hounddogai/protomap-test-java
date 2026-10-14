package com.acme.finance.closeops.consolidation.review;

import java.util.ArrayList;
import java.util.List;

public record FallbackConsolidationRollupUpdatedAtRangeRule(
        int min,
        int max) implements FallbackConsolidationRollupRule {
    @Override
    public List<String> check(FallbackConsolidationRollup item) {
        int value = item.getUpdatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("updated at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("updated at %s is above %s", value, max));
        }
        return problems;
    }
}
