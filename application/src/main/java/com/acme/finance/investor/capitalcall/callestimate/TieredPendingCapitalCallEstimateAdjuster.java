package com.acme.finance.investor.capitalcall.callestimate;

import java.util.List;

public record TieredPendingCapitalCallEstimateAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PendingCapitalCallEstimateModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PendingCapitalCallEstimate item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
