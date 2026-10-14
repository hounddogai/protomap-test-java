package com.acme.finance.credit.creditline.checkpoint;

import java.util.List;

public record TieredCreditLineCheckpointAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CreditLineCheckpointModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CreditLineCheckpoint item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
