package com.acme.finance.fpna.variance.target;

import java.util.List;

public record TieredLegacyVarianceTargetAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LegacyVarianceTargetFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LegacyVarianceTarget item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
