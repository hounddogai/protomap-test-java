package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import java.util.Map;

public record UnitGlobalConsolidationRollupAdjuster(
        Map<String, Double> factors) implements GlobalConsolidationRollupModifier {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(GlobalConsolidationRollup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
