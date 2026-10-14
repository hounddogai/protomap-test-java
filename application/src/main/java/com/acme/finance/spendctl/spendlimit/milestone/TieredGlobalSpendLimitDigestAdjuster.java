package com.acme.finance.spendctl.spendlimit.milestone;

import java.util.List;

public record TieredGlobalSpendLimitDigestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements GlobalSpendLimitDigestAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(GlobalSpendLimitDigest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
