package com.acme.finance.spendctl.receipt.agreement;

public record PercentReceiptCheckpointAdjuster(double percent) implements ReceiptCheckpointStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReceiptCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
