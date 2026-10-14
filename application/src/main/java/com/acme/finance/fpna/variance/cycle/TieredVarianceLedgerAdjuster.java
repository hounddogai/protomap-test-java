package com.acme.finance.fpna.variance.cycle;

import java.util.List;

public record TieredVarianceLedgerAdjuster(List<Double> bounds, List<Double> rates) implements VarianceLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(VarianceLedger item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
