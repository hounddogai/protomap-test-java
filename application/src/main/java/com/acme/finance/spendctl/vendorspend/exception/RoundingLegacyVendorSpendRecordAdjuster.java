package com.acme.finance.spendctl.vendorspend.exception;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyVendorSpendRecordAdjuster(double step) implements LegacyVendorSpendRecordFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyVendorSpendRecord item, double value) {
        return Numbers.roundTo(value, step);
    }
}
