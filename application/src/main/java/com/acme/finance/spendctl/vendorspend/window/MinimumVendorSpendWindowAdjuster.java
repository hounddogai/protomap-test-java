package com.acme.finance.spendctl.vendorspend.window;

public record MinimumVendorSpendWindowAdjuster(double minimum) implements VendorSpendWindowFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(VendorSpendWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
