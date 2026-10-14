package com.acme.finance.spendctl.receipt.notice;

public record ReceiptVarianceCapacityOffsetAdjuster(double weight) implements ReceiptVarianceModifier {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(ReceiptVariance item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
