package com.acme.finance.fpna.variance.profile;

import java.util.List;

public record TieredVarianceSnapshotAdjuster(
        List<Double> bounds,
        List<Double> rates) implements VarianceSnapshotFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(VarianceSnapshot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
