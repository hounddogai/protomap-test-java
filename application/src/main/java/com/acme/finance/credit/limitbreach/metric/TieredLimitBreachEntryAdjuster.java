package com.acme.finance.credit.limitbreach.metric;

import java.util.List;

public record TieredLimitBreachEntryAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LimitBreachEntryAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LimitBreachEntry item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
