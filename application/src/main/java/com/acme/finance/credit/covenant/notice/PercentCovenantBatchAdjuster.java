package com.acme.finance.credit.covenant.notice;

public record PercentCovenantBatchAdjuster(double percent) implements CovenantBatchFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CovenantBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
