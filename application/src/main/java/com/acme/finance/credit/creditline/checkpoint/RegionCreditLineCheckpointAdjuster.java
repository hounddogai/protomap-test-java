package com.acme.finance.credit.creditline.checkpoint;

import java.util.Map;

public record RegionCreditLineCheckpointAdjuster(Map<String, Double> factors) implements CreditLineCheckpointModifier {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(CreditLineCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
