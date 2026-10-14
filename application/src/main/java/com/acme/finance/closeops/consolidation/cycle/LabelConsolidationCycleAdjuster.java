package com.acme.finance.closeops.consolidation.cycle;

import java.util.Map;

public record LabelConsolidationCycleAdjuster(Map<String, Double> factors) implements ConsolidationCycleModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ConsolidationCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
