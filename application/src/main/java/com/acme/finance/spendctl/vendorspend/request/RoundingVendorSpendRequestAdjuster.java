package com.acme.finance.spendctl.vendorspend.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingVendorSpendRequestAdjuster(double step) implements VendorSpendRequestStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(VendorSpendRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
