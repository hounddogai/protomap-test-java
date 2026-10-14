package com.acme.finance.revrec.deferral.review;

import java.util.List;

public record TieredPrimaryDeferralTierAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryDeferralTierStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryDeferralTier item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
