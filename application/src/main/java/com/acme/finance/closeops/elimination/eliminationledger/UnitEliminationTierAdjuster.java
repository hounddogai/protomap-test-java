package com.acme.finance.closeops.elimination.eliminationledger;

import java.util.Map;

public record UnitEliminationTierAdjuster(Map<String, Double> factors) implements EliminationTierAdjuster {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(EliminationTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
