package com.acme.finance.spendctl.receipt.baseline;

public record PercentReceiptBatchAdjuster(double percent) implements ReceiptBatchStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReceiptBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
