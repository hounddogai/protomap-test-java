package com.acme.finance.spendctl.vendorspend.summary;

import java.util.List;

public record TieredVendorSpendAssignmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements VendorSpendAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(VendorSpendAssignment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
