package com.acme.finance.cashmgmt.bankstatement.draft;

public record BankStatementDraftBookingDateOffsetAdjuster(double weight) implements BankStatementDraftStep {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(BankStatementDraft item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
