package com.acme.finance.revrec.billing.notice;

import java.util.List;

public record TieredPrimaryBillingTierAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryBillingTierStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryBillingTier item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
