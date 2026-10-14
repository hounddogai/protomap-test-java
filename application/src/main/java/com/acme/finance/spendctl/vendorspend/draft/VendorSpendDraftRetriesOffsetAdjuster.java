package com.acme.finance.spendctl.vendorspend.draft;

public record VendorSpendDraftRetriesOffsetAdjuster(double weight) implements VendorSpendDraftStep {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(VendorSpendDraft item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
