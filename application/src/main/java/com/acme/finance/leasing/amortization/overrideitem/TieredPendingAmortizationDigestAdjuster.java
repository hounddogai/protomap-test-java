package com.acme.finance.leasing.amortization.overrideitem;

import java.util.List;

public record TieredPendingAmortizationDigestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PendingAmortizationDigestAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PendingAmortizationDigest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
