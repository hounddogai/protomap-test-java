package com.acme.finance.spendctl.vendorspend.spendmilestone;

import java.util.List;

public record TieredVendorSpendBaselineAdjuster(
        List<Double> bounds,
        List<Double> rates) implements VendorSpendBaselineModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(VendorSpendBaseline item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
