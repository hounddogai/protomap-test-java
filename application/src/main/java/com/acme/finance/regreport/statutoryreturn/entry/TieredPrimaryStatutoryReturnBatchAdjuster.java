package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.List;

public record TieredPrimaryStatutoryReturnBatchAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryStatutoryReturnBatchModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryStatutoryReturnBatch item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
