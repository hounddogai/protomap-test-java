package com.acme.finance.investor.distribution.policy;

import java.util.List;

public record TieredDistributionAgreementAdjuster(
        List<Double> bounds,
        List<Double> rates) implements DistributionAgreementModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DistributionAgreement item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
