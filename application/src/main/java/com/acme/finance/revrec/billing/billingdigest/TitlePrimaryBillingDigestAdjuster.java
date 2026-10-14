package com.acme.finance.revrec.billing.billingdigest;

import java.util.Map;

public record TitlePrimaryBillingDigestAdjuster(Map<String, Double> factors) implements PrimaryBillingDigestStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PrimaryBillingDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
