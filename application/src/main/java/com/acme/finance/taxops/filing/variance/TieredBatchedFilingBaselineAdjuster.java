package com.acme.finance.taxops.filing.variance;

import java.util.List;

public record TieredBatchedFilingBaselineAdjuster(
        List<Double> bounds,
        List<Double> rates) implements BatchedFilingBaselineFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BatchedFilingBaseline item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
