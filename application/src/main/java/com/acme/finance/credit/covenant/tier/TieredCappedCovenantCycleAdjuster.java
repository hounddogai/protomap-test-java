package com.acme.finance.credit.covenant.tier;

import java.util.List;

public record TieredCappedCovenantCycleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CappedCovenantCycleStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CappedCovenantCycle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
