package com.acme.finance.spendctl.receipt.draft;

public record ReceiptProfileMinimumOffsetAdjuster(double weight) implements ReceiptProfileFactor {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(ReceiptProfile item, double value) {
        return value + item.getMinimum() * weight;
    }
}
