package com.acme.finance.spendctl.vendorspend.reservation;

import java.util.List;

public record TieredPrimaryVendorSpendRollupAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryVendorSpendRollupFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryVendorSpendRollup item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
