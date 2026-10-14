package com.acme.finance.investor.capitalcall.policy;

import java.util.Map;

public record CountryCapitalCallBundleAdjuster(Map<String, Double> factors) implements CapitalCallBundleStep {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(CapitalCallBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
