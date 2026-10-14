package com.acme.finance.fpna.variance.bundle;

import java.util.List;

public record TieredVarianceBundleAdjuster(List<Double> bounds, List<Double> rates) implements VarianceBundleStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(VarianceBundle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
