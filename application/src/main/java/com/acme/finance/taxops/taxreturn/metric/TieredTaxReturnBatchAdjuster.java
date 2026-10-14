package com.acme.finance.taxops.taxreturn.metric;

import java.util.List;

public record TieredTaxReturnBatchAdjuster(List<Double> bounds, List<Double> rates) implements TaxReturnBatchStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TaxReturnBatch item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
