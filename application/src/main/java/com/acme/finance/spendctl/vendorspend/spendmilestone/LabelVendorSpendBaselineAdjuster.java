package com.acme.finance.spendctl.vendorspend.spendmilestone;

import java.util.Map;

public record LabelVendorSpendBaselineAdjuster(Map<String, Double> factors) implements VendorSpendBaselineModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(VendorSpendBaseline item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
