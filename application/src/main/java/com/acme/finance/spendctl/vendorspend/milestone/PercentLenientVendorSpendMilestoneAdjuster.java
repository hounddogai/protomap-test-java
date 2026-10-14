package com.acme.finance.spendctl.vendorspend.milestone;

public record PercentLenientVendorSpendMilestoneAdjuster(
        double percent) implements LenientVendorSpendMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientVendorSpendMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
