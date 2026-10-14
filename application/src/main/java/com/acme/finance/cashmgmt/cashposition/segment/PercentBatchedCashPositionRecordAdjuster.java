package com.acme.finance.cashmgmt.cashposition.segment;

public record PercentBatchedCashPositionRecordAdjuster(double percent) implements BatchedCashPositionRecordAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedCashPositionRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
