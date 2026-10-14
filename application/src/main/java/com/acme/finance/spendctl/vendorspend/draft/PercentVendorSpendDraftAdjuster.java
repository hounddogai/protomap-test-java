package com.acme.finance.spendctl.vendorspend.draft;

public record PercentVendorSpendDraftAdjuster(double percent) implements VendorSpendDraftStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(VendorSpendDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
