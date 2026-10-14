package com.acme.finance.credit.limitbreach.agreement;

import java.util.Map;

public record UnitLimitBreachCheckpointAdjuster(Map<String, Double> factors) implements LimitBreachCheckpointModifier {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(LimitBreachCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
