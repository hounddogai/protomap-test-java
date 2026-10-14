package com.acme.finance.spendctl.receipt.draft;

public record ReceiptDraftRetriesOffsetAdjuster(double weight) implements ReceiptDraftModifier {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(ReceiptDraft item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
