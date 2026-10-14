package com.acme.finance.closeops.consolidation.quota;

import java.util.ArrayList;
import java.util.List;

public record SeasonalConsolidationRollupRatioRangeRule(
        double min,
        double max) implements SeasonalConsolidationRollupRule {
    @Override
    public List<String> check(SeasonalConsolidationRollup item) {
        double value = item.getRatio();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ratio %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ratio %s is above %s", value, max));
        }
        return problems;
    }
}
