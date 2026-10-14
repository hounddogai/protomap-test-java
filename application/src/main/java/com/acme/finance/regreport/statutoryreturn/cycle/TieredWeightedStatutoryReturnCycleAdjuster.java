package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.List;

public record TieredWeightedStatutoryReturnCycleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements WeightedStatutoryReturnCycleModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(WeightedStatutoryReturnCycle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
