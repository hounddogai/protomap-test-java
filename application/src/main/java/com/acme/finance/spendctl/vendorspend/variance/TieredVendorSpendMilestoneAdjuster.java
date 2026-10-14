package com.acme.finance.spendctl.vendorspend.variance;

import java.util.List;

public record TieredVendorSpendMilestoneAdjuster(
        List<Double> bounds,
        List<Double> rates) implements VendorSpendMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(VendorSpendMilestone item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
