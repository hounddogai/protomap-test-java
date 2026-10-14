package com.acme.finance.spendctl.receipt.agreement;

public record ReceiptCheckpointRateOffsetAdjuster(double weight) implements ReceiptCheckpointStep {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(ReceiptCheckpoint item, double value) {
        return value + item.getRate() * weight;
    }
}
