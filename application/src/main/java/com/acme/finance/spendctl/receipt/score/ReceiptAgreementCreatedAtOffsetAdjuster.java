package com.acme.finance.spendctl.receipt.score;

public record ReceiptAgreementCreatedAtOffsetAdjuster(double weight) implements ReceiptAgreementFactor {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(ReceiptAgreement item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
