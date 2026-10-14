package com.acme.finance.taxops.provision.allocation;

import java.util.Map;

public record TitleProvisionReviewAdjuster(Map<String, Double> factors) implements ProvisionReviewStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ProvisionReview item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
