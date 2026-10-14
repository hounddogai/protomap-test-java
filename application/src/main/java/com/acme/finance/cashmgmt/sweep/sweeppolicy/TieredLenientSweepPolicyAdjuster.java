package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.List;

public record TieredLenientSweepPolicyAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LenientSweepPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LenientSweepPolicy item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
