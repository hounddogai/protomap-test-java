package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.Map;

public record LabelDistributionQuotaAdjuster(Map<String, Double> factors) implements DistributionQuotaStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(DistributionQuota item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
