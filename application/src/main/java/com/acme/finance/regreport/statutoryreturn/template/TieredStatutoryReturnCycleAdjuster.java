package com.acme.finance.regreport.statutoryreturn.template;

import java.util.List;

public record TieredStatutoryReturnCycleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StatutoryReturnCycleAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StatutoryReturnCycle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
