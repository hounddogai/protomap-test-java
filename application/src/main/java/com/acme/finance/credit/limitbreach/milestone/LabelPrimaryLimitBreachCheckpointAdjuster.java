package com.acme.finance.credit.limitbreach.milestone;

import java.util.Map;

public record LabelPrimaryLimitBreachCheckpointAdjuster(
        Map<String, Double> factors) implements PrimaryLimitBreachCheckpointFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PrimaryLimitBreachCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
