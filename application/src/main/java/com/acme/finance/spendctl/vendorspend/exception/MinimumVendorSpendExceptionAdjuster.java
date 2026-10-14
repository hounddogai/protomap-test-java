package com.acme.finance.spendctl.vendorspend.exception;

public record MinimumVendorSpendExceptionAdjuster(double minimum) implements VendorSpendExceptionStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(VendorSpendException item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
