package com.acme.finance.investor.capitalcall.rule;

public record CapitalCallDraftCreatedAtOffsetAdjuster(double weight) implements CapitalCallDraftFactor {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(CapitalCallDraft item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
