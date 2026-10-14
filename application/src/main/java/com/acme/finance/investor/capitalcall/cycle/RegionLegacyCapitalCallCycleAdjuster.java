package com.acme.finance.investor.capitalcall.cycle;

import java.util.Map;

public record RegionLegacyCapitalCallCycleAdjuster(Map<String, Double> factors) implements LegacyCapitalCallCycleStep {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(LegacyCapitalCallCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
