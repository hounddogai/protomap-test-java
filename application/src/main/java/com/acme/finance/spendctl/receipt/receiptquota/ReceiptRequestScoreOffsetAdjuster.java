package com.acme.finance.spendctl.receipt.receiptquota;

public record ReceiptRequestScoreOffsetAdjuster(double weight) implements ReceiptRequestFactor {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(ReceiptRequest item, double value) {
        return value + item.getScore() * weight;
    }
}
