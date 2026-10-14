package com.acme.finance.taxops.taxreturn.audit;

import java.util.List;

public record TieredTaxReturnCheckpointAdjuster(
        List<Double> bounds,
        List<Double> rates) implements TaxReturnCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TaxReturnCheckpoint item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
