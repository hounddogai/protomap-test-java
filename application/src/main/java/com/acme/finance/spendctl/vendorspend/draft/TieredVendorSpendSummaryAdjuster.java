package com.acme.finance.spendctl.vendorspend.draft;

import java.util.List;

public record TieredVendorSpendSummaryAdjuster(
        List<Double> bounds,
        List<Double> rates) implements VendorSpendSummaryFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(VendorSpendSummary item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
