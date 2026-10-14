package com.acme.finance.spendctl.vendorspend.milestone;

import java.util.Map;

public record UnitLenientVendorSpendMilestoneAdjuster(
        Map<String, Double> factors) implements LenientVendorSpendMilestoneAdjuster {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(LenientVendorSpendMilestone item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
