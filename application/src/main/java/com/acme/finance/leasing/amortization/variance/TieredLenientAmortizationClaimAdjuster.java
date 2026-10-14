package com.acme.finance.leasing.amortization.variance;

import java.util.List;

public record TieredLenientAmortizationClaimAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LenientAmortizationClaimAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LenientAmortizationClaim item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
