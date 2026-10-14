package com.acme.finance.spendctl.receipt.notice;

public record DefaultReceiptTemplatePriorityOffsetAdjuster(double weight) implements DefaultReceiptTemplateStep {
    @Override
    public String describe() {
        return String.format("plus priority times %s", weight);
    }

    @Override
    public double adjust(DefaultReceiptTemplate item, double value) {
        return value + (double) item.getPriority() * weight;
    }
}
