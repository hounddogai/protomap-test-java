package com.acme.finance.leasing.lease.agreement;

import java.util.List;

public record TieredGlobalLeaseBudgetAdjuster(
        List<Double> bounds,
        List<Double> rates) implements GlobalLeaseBudgetFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(GlobalLeaseBudget item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
