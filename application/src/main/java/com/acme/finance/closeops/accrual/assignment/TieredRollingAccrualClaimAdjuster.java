package com.acme.finance.closeops.accrual.assignment;

import java.util.List;

public record TieredRollingAccrualClaimAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RollingAccrualClaimModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RollingAccrualClaim item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
