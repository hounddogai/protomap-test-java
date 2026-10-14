package com.acme.finance.spendctl.vendorspend.rollup;

import java.util.Map;

public record SourceTieredVendorSpendMilestoneAdjuster(
        Map<String, Double> factors) implements TieredVendorSpendMilestoneStep {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(TieredVendorSpendMilestone item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
