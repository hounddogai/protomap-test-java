package com.acme.finance.spendctl.spendlimit.window;

import java.util.List;

public record TieredSpendLimitWindowAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SpendLimitWindowAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SpendLimitWindow item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
