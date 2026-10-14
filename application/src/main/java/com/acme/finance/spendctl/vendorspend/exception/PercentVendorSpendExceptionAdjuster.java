package com.acme.finance.spendctl.vendorspend.exception;

public record PercentVendorSpendExceptionAdjuster(double percent) implements VendorSpendExceptionStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(VendorSpendException item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
