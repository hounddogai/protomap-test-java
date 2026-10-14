package com.acme.finance.closeops.accrual.window;

import java.util.List;

public record TieredAccrualAllocationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AccrualAllocationModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AccrualAllocation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
