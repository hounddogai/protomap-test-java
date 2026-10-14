package com.acme.finance.spendctl.vendorspend.request;

import java.util.Map;

public record NameVendorSpendRequestAdjuster(Map<String, Double> factors) implements VendorSpendRequestStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(VendorSpendRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
