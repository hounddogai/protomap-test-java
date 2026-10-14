package com.acme.finance.spendctl.vendorspend.milestone;

public record CapLenientVendorSpendMilestoneAdjuster(double cap) implements LenientVendorSpendMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientVendorSpendMilestone item, double value) {
        return Math.min(value, cap);
    }
}
