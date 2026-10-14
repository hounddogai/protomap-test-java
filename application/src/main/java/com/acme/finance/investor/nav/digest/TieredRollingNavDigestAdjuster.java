package com.acme.finance.investor.nav.digest;

import java.util.List;

public record TieredRollingNavDigestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RollingNavDigestModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RollingNavDigest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
