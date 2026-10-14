package com.acme.finance.spendctl.vendorspend.spendvariance;

public record CapDefaultVendorSpendPlanAdjuster(double cap) implements DefaultVendorSpendPlanStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultVendorSpendPlan item, double value) {
        return Math.min(value, cap);
    }
}
