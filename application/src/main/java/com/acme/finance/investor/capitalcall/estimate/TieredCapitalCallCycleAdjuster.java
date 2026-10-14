package com.acme.finance.investor.capitalcall.estimate;

import java.util.List;

public record TieredCapitalCallCycleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CapitalCallCycleAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CapitalCallCycle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
