package com.acme.finance.investor.capitalcall.estimate;

import java.util.List;

public record TieredCapitalCallCheckpointAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CapitalCallCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CapitalCallCheckpoint item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
