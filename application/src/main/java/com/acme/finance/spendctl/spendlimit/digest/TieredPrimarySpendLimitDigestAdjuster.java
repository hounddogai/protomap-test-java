package com.acme.finance.spendctl.spendlimit.digest;

import java.util.List;

public record TieredPrimarySpendLimitDigestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimarySpendLimitDigestFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimarySpendLimitDigest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
