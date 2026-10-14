package com.acme.finance.spendctl.vendorspend.draft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingVendorSpendDraftAdjuster(double step) implements VendorSpendDraftStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(VendorSpendDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
