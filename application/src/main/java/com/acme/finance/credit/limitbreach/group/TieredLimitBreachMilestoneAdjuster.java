package com.acme.finance.credit.limitbreach.group;

import java.util.List;

public record TieredLimitBreachMilestoneAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LimitBreachMilestoneModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LimitBreachMilestone item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
