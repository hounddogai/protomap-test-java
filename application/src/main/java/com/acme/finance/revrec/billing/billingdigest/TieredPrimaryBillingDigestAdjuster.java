package com.acme.finance.revrec.billing.billingdigest;

import java.util.List;

public record TieredPrimaryBillingDigestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryBillingDigestStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryBillingDigest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
