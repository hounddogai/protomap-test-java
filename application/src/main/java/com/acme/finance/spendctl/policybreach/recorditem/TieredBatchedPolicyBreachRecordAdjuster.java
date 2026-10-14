package com.acme.finance.spendctl.policybreach.recorditem;

import java.util.List;

public record TieredBatchedPolicyBreachRecordAdjuster(
        List<Double> bounds,
        List<Double> rates) implements BatchedPolicyBreachRecordFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BatchedPolicyBreachRecord item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
