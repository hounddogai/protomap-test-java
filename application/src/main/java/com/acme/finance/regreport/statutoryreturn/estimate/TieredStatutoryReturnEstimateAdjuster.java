package com.acme.finance.regreport.statutoryreturn.estimate;

import java.util.List;

public record TieredStatutoryReturnEstimateAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StatutoryReturnEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StatutoryReturnEstimate item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
