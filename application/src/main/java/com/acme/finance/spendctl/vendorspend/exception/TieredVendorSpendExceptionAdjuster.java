package com.acme.finance.spendctl.vendorspend.exception;

import java.util.List;

public record TieredVendorSpendExceptionAdjuster(
        List<Double> bounds,
        List<Double> rates) implements VendorSpendExceptionStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(VendorSpendException item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
