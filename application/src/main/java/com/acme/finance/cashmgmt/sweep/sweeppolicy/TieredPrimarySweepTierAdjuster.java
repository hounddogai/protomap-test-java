package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.List;

public record TieredPrimarySweepTierAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimarySweepTierAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimarySweepTier item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
