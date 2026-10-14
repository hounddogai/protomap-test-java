package com.acme.finance.spendctl.vendorspend.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingVendorSpendProfileAdjuster(double step) implements VendorSpendProfileAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(VendorSpendProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}
