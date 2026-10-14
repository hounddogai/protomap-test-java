package com.acme.finance.spendctl.vendorspend.spendvariance;

public record MinimumRollingVendorSpendVarianceAdjuster(double minimum) implements RollingVendorSpendVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingVendorSpendVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
