package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.List;

public record TieredBatchedCashPositionRecordAdjuster(
        List<Double> bounds,
        List<Double> rates) implements BatchedCashPositionRecordAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BatchedCashPositionRecord item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
