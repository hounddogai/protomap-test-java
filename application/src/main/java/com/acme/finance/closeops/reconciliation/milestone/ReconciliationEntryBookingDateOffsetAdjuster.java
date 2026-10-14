package com.acme.finance.closeops.reconciliation.milestone;

public record ReconciliationEntryBookingDateOffsetAdjuster(double weight) implements ReconciliationEntryModifier {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(ReconciliationEntry item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
