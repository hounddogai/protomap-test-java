package com.acme.finance.closeops.elimination.segment;

import java.util.Map;

public record UnitEliminationBundleAdjuster(Map<String, Double> factors) implements EliminationBundleModifier {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(EliminationBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
