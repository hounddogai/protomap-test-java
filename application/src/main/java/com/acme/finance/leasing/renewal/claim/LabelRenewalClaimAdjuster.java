package com.acme.finance.leasing.renewal.claim;

import java.util.Map;

public record LabelRenewalClaimAdjuster(Map<String, Double> factors) implements RenewalClaimStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(RenewalClaim item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
