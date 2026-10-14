package com.acme.finance.closeops.elimination.cycle;

import java.util.Map;

public record SourceEliminationCycleAdjuster(Map<String, Double> factors) implements EliminationCycleFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(EliminationCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
