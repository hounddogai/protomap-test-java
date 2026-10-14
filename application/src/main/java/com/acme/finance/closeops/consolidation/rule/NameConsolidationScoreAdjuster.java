package com.acme.finance.closeops.consolidation.rule;

import java.util.Map;

public record NameConsolidationScoreAdjuster(Map<String, Double> factors) implements ConsolidationScoreModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(ConsolidationScore item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
