package com.acme.finance.cashmgmt.pool.claim;

import java.util.List;

public record TieredRollingPoolDigestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RollingPoolDigestStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RollingPoolDigest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
