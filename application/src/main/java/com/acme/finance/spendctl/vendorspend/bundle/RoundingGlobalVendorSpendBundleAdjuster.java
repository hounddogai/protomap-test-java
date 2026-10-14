package com.acme.finance.spendctl.vendorspend.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalVendorSpendBundleAdjuster(double step) implements GlobalVendorSpendBundleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalVendorSpendBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
