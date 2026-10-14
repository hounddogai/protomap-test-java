package com.acme.finance.spendctl.vendorspend.draft;

public record MinimumVendorSpendDraftAdjuster(double minimum) implements VendorSpendDraftStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(VendorSpendDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
