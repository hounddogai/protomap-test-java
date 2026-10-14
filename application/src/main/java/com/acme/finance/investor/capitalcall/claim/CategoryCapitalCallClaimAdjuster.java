package com.acme.finance.investor.capitalcall.claim;

import java.util.Map;

public record CategoryCapitalCallClaimAdjuster(Map<String, Double> factors) implements CapitalCallClaimStep {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(CapitalCallClaim item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
