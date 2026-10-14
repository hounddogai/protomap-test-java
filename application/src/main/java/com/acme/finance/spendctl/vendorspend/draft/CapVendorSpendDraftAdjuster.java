package com.acme.finance.spendctl.vendorspend.draft;

public record CapVendorSpendDraftAdjuster(double cap) implements VendorSpendDraftStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(VendorSpendDraft item, double value) {
        return Math.min(value, cap);
    }
}
