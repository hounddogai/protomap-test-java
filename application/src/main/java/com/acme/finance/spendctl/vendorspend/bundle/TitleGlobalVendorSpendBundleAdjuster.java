package com.acme.finance.spendctl.vendorspend.bundle;

import java.util.Map;

public record TitleGlobalVendorSpendBundleAdjuster(
        Map<String, Double> factors) implements GlobalVendorSpendBundleFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(GlobalVendorSpendBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
