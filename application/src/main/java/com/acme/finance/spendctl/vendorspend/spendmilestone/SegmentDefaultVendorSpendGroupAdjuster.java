package com.acme.finance.spendctl.vendorspend.spendmilestone;

import java.util.Map;

public record SegmentDefaultVendorSpendGroupAdjuster(
        Map<String, Double> factors) implements DefaultVendorSpendGroupAdjuster {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(DefaultVendorSpendGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
