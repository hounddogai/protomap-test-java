package com.acme.finance.spendctl.vendorspend.rollup;

public record CapTieredVendorSpendMilestoneAdjuster(double cap) implements TieredVendorSpendMilestoneStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredVendorSpendMilestone item, double value) {
        return Math.min(value, cap);
    }
}
