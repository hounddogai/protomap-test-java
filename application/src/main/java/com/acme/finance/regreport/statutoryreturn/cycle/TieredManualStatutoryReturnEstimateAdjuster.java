package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.List;

public record TieredManualStatutoryReturnEstimateAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ManualStatutoryReturnEstimateModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ManualStatutoryReturnEstimate item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
