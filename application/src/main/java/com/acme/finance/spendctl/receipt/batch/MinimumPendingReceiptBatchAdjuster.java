package com.acme.finance.spendctl.receipt.batch;

public record MinimumPendingReceiptBatchAdjuster(double minimum) implements PendingReceiptBatchStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingReceiptBatch item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
