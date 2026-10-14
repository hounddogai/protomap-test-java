package com.acme.finance.spendctl.receipt.preference;

public record ReceiptTemplateRetriesOffsetAdjuster(double weight) implements ReceiptTemplateFactor {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(ReceiptTemplate item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
