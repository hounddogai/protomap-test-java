package com.acme.finance.spendctl.vendorspend.rollup;

import java.util.List;

public record TieredVendorSpendOverrideAdjuster(
        List<Double> bounds,
        List<Double> rates) implements VendorSpendOverrideModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(VendorSpendOverride item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
