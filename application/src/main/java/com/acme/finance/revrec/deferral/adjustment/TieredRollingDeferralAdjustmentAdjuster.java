package com.acme.finance.revrec.deferral.adjustment;

import java.util.List;

public record TieredRollingDeferralAdjustmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RollingDeferralAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RollingDeferralAdjustment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
