package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingVendorSpendVarianceAdjuster(double step) implements RollingVendorSpendVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingVendorSpendVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
