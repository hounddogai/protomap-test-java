package com.acme.finance.credit.limitbreach.agreement;

import java.util.List;

public record TieredLimitBreachCheckpointAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LimitBreachCheckpointModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LimitBreachCheckpoint item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
