package com.acme.finance.spendctl.vendorspend.summary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedVendorSpendSummaryAdjuster(double step) implements CappedVendorSpendSummaryFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedVendorSpendSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
