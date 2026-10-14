package com.acme.finance.cashmgmt.sweep.policy;

import java.util.List;

public record TieredPrimarySweepPolicyAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimarySweepPolicyStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimarySweepPolicy item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
