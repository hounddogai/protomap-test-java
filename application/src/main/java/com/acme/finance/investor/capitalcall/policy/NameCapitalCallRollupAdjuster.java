package com.acme.finance.investor.capitalcall.policy;

import java.util.Map;

public record NameCapitalCallRollupAdjuster(Map<String, Double> factors) implements CapitalCallRollupStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(CapitalCallRollup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
