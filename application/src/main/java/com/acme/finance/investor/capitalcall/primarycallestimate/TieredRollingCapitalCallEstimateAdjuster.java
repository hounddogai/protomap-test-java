package com.acme.finance.investor.capitalcall.primarycallestimate;

import java.util.List;

public record TieredRollingCapitalCallEstimateAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RollingCapitalCallEstimateStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RollingCapitalCallEstimate item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
