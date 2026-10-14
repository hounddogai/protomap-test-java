package com.acme.finance.closeops.consolidation.consolidationrule;

import java.util.Map;

public record TitleConsolidationRecordAdjuster(Map<String, Double> factors) implements ConsolidationRecordModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ConsolidationRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
