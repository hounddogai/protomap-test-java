package com.acme.finance.spendctl.vendorspend.adjustment;

public record MinimumVendorSpendAdjustmentAdjuster(double minimum) implements VendorSpendAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(VendorSpendAdjustment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
