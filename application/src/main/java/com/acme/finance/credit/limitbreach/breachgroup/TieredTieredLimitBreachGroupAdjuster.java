package com.acme.finance.credit.limitbreach.breachgroup;

import java.util.List;

public record TieredTieredLimitBreachGroupAdjuster(
        List<Double> bounds,
        List<Double> rates) implements TieredLimitBreachGroupModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TieredLimitBreachGroup item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
