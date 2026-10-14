package com.acme.finance.closeops.accrual.slot;

import java.util.List;

public record TieredRegionalAccrualPlanAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RegionalAccrualPlanStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RegionalAccrualPlan item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
