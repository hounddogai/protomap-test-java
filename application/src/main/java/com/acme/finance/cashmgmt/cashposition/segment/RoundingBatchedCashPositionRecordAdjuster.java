package com.acme.finance.cashmgmt.cashposition.segment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedCashPositionRecordAdjuster(double step) implements BatchedCashPositionRecordAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedCashPositionRecord item, double value) {
        return Numbers.roundTo(value, step);
    }
}
