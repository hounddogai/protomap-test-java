package com.acme.finance.spendctl.vendorspend.rollup;

public record PercentTieredVendorSpendMilestoneAdjuster(double percent) implements TieredVendorSpendMilestoneStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredVendorSpendMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
