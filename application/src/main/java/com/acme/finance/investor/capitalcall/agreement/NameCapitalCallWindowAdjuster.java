package com.acme.finance.investor.capitalcall.agreement;

import java.util.Map;

public record NameCapitalCallWindowAdjuster(Map<String, Double> factors) implements CapitalCallWindowAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(CapitalCallWindow item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
