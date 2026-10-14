package com.acme.finance.investor.capitalcall.budget;

import java.util.Map;

public record CategoryCapitalCallQuotaAdjuster(Map<String, Double> factors) implements CapitalCallQuotaModifier {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(CapitalCallQuota item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
