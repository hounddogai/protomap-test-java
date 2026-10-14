package com.acme.finance.cashmgmt.cashposition.segment;

public record CapBatchedCashPositionRecordAdjuster(double cap) implements BatchedCashPositionRecordAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedCashPositionRecord item, double value) {
        return Math.min(value, cap);
    }
}
