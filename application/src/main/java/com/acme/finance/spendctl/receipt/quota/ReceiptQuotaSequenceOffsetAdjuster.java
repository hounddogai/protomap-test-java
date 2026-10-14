package com.acme.finance.spendctl.receipt.quota;

public record ReceiptQuotaSequenceOffsetAdjuster(double weight) implements ReceiptQuotaStep {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(ReceiptQuota item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
