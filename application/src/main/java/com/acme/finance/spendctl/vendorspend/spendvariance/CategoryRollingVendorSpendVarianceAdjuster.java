package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.Map;

public record CategoryRollingVendorSpendVarianceAdjuster(
        Map<String, Double> factors) implements RollingVendorSpendVarianceAdjuster {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(RollingVendorSpendVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
