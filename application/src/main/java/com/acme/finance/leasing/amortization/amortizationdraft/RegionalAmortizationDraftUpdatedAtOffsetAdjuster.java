package com.acme.finance.leasing.amortization.amortizationdraft;

public record RegionalAmortizationDraftUpdatedAtOffsetAdjuster(double weight) implements RegionalAmortizationDraftStep {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(RegionalAmortizationDraft item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
