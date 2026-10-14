package com.acme.finance.spendctl.vendorspend.exception;

public record MinimumLegacyVendorSpendRecordAdjuster(double minimum) implements LegacyVendorSpendRecordFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyVendorSpendRecord item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
