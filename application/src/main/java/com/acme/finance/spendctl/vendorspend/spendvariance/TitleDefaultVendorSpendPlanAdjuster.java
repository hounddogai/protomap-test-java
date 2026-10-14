package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.Map;

public record TitleDefaultVendorSpendPlanAdjuster(Map<String, Double> factors) implements DefaultVendorSpendPlanStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(DefaultVendorSpendPlan item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
