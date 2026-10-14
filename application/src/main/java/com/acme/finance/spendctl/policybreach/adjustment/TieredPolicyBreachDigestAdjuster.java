package com.acme.finance.spendctl.policybreach.adjustment;

import java.util.List;

public record TieredPolicyBreachDigestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PolicyBreachDigestAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PolicyBreachDigest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
