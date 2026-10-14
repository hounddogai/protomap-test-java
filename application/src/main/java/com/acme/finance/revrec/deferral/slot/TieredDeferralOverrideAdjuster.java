package com.acme.finance.revrec.deferral.slot;

import java.util.List;

public record TieredDeferralOverrideAdjuster(List<Double> bounds, List<Double> rates) implements DeferralOverrideStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DeferralOverride item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
