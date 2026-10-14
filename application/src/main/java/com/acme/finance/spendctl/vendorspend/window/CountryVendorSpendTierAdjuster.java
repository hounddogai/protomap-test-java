package com.acme.finance.spendctl.vendorspend.window;

import java.util.Map;

public record CountryVendorSpendTierAdjuster(Map<String, Double> factors) implements VendorSpendTierFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(VendorSpendTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
