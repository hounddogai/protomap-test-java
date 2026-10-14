package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingVendorSpendWindowAdjuster(double step) implements VendorSpendWindowFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(VendorSpendWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
