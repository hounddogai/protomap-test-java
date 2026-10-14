package com.acme.finance.taxops.taxreturn.batch;

import java.util.List;

public record TieredCappedTaxReturnCheckpointAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CappedTaxReturnCheckpointFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CappedTaxReturnCheckpoint item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
