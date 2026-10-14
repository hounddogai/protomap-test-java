package com.acme.finance.spendctl.vendorspend.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingVendorSpendRecordAdjuster(double step) implements VendorSpendRecordFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(VendorSpendRecord item, double value) {
        return Numbers.roundTo(value, step);
    }
}
