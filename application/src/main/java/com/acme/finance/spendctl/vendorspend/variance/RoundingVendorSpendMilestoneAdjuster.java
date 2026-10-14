package com.acme.finance.spendctl.vendorspend.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingVendorSpendMilestoneAdjuster(double step) implements VendorSpendMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(VendorSpendMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
