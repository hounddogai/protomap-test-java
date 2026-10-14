package com.acme.finance.spendctl.vendorspend.plan;

public record MinimumLenientVendorSpendBaselineAdjuster(double minimum) implements LenientVendorSpendBaselineFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientVendorSpendBaseline item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
