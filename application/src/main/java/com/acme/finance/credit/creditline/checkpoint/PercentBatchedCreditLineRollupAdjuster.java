package com.acme.finance.credit.creditline.checkpoint;

public record PercentBatchedCreditLineRollupAdjuster(double percent) implements BatchedCreditLineRollupStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedCreditLineRollup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
