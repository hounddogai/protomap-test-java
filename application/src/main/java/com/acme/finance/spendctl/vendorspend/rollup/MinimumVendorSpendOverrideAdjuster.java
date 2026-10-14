package com.acme.finance.spendctl.vendorspend.rollup;

public record MinimumVendorSpendOverrideAdjuster(double minimum) implements VendorSpendOverrideModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(VendorSpendOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
