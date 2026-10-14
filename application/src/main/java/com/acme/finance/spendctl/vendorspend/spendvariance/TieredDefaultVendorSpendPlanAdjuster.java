package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.List;

public record TieredDefaultVendorSpendPlanAdjuster(
        List<Double> bounds,
        List<Double> rates) implements DefaultVendorSpendPlanStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DefaultVendorSpendPlan item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
