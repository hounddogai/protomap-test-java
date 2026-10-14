package com.acme.finance.investor.allocation.allocationvariance;

import java.util.List;

public record TieredPrimaryAllocationVarianceAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryAllocationVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryAllocationVariance item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
