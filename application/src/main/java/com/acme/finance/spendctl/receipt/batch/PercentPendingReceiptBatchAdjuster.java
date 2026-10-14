package com.acme.finance.spendctl.receipt.batch;

public record PercentPendingReceiptBatchAdjuster(double percent) implements PendingReceiptBatchStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingReceiptBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
