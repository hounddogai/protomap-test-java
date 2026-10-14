package com.acme.finance.credit.exposure.segment;

import java.util.List;

public record TieredBatchedExposureBundleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements BatchedExposureBundleAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BatchedExposureBundle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
