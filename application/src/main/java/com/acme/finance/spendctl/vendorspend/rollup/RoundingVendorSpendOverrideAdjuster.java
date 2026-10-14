package com.acme.finance.spendctl.vendorspend.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingVendorSpendOverrideAdjuster(double step) implements VendorSpendOverrideModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(VendorSpendOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
