package com.acme.finance.spendctl.receipt.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingReceiptCheckpointAdjuster(double step) implements ReceiptCheckpointStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ReceiptCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
