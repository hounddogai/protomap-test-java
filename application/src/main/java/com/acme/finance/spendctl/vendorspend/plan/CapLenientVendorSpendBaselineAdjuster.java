package com.acme.finance.spendctl.vendorspend.plan;

public record CapLenientVendorSpendBaselineAdjuster(double cap) implements LenientVendorSpendBaselineFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientVendorSpendBaseline item, double value) {
        return Math.min(value, cap);
    }
}
