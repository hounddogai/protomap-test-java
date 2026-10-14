package com.acme.finance.taxops.provision.provisionexception;

import java.util.Map;

public record LabelRegionalProvisionReviewAdjuster(Map<String, Double> factors) implements RegionalProvisionReviewStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(RegionalProvisionReview item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
