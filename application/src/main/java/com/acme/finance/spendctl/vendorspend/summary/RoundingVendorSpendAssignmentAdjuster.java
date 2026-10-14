package com.acme.finance.spendctl.vendorspend.summary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingVendorSpendAssignmentAdjuster(double step) implements VendorSpendAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(VendorSpendAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
