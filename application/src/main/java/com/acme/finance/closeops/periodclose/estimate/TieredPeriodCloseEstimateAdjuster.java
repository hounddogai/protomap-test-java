package com.acme.finance.closeops.periodclose.estimate;

import java.util.List;

public record TieredPeriodCloseEstimateAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PeriodCloseEstimateFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PeriodCloseEstimate item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
