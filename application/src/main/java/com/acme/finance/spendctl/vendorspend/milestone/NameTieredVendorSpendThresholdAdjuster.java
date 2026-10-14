package com.acme.finance.spendctl.vendorspend.milestone;

import java.util.Map;

public record NameTieredVendorSpendThresholdAdjuster(
        Map<String, Double> factors) implements TieredVendorSpendThresholdAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(TieredVendorSpendThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
