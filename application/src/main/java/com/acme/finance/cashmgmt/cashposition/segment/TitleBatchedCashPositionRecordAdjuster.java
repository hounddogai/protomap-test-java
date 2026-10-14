package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.Map;

public record TitleBatchedCashPositionRecordAdjuster(
        Map<String, Double> factors) implements BatchedCashPositionRecordAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(BatchedCashPositionRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
