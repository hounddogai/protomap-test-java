package com.acme.finance.investor.capitalcall.budget;

import java.util.Map;

public record RegionCapitalCallDigestAdjuster(Map<String, Double> factors) implements CapitalCallDigestFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(CapitalCallDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
