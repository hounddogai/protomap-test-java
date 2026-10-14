package com.acme.finance.spendctl.vendorspend.spendvariance;

public record PercentDefaultVendorSpendPlanAdjuster(double percent) implements DefaultVendorSpendPlanStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultVendorSpendPlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
