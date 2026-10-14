package com.acme.finance.spendctl.receipt.batch;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingReceiptBatchAdjuster(double step) implements PendingReceiptBatchStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingReceiptBatch item, double value) {
        return Numbers.roundTo(value, step);
    }
}
