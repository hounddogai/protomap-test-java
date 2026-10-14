package com.acme.finance.leasing.amortization.rule;

import java.util.List;

public record TieredAmortizationClaimAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AmortizationClaimFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AmortizationClaim item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
