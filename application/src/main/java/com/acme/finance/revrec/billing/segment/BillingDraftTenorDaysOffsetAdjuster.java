package com.acme.finance.revrec.billing.segment;

public record BillingDraftTenorDaysOffsetAdjuster(double weight) implements BillingDraftFactor {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(BillingDraft item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
