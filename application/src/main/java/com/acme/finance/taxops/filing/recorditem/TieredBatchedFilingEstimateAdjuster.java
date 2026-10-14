package com.acme.finance.taxops.filing.recorditem;

import java.util.List;

public record TieredBatchedFilingEstimateAdjuster(
        List<Double> bounds,
        List<Double> rates) implements BatchedFilingEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BatchedFilingEstimate item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
