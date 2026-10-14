package com.acme.finance.spendctl.vendorspend.adjustment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingVendorSpendAdjustmentAdjuster(double step) implements VendorSpendAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(VendorSpendAdjustment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
