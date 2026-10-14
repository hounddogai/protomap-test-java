package com.acme.finance.spendctl.vendorspend.spendvariance;

public record MinimumDefaultVendorSpendPlanAdjuster(double minimum) implements DefaultVendorSpendPlanStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultVendorSpendPlan item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
