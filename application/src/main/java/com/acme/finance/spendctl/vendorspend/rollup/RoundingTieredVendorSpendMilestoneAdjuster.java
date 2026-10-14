package com.acme.finance.spendctl.vendorspend.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredVendorSpendMilestoneAdjuster(double step) implements TieredVendorSpendMilestoneStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredVendorSpendMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
