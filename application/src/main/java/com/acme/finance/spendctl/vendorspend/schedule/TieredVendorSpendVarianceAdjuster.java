package com.acme.finance.spendctl.vendorspend.schedule;

import java.util.List;

public record TieredVendorSpendVarianceAdjuster(
        List<Double> bounds,
        List<Double> rates) implements VendorSpendVarianceModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(VendorSpendVariance item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
