package com.acme.finance.investor.nav.budget;

import java.util.List;

public record TieredNavAdjustmentAdjuster(List<Double> bounds, List<Double> rates) implements NavAdjustmentStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(NavAdjustment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
