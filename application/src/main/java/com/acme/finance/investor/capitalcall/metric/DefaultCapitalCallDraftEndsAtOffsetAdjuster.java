package com.acme.finance.investor.capitalcall.metric;

public record DefaultCapitalCallDraftEndsAtOffsetAdjuster(double weight) implements DefaultCapitalCallDraftModifier {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(DefaultCapitalCallDraft item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
