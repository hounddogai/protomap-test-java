package com.acme.finance.leasing.amortization.draft;

public record AmortizationDraftUpdatedAtOffsetAdjuster(double weight) implements AmortizationDraftStep {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(AmortizationDraft item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
