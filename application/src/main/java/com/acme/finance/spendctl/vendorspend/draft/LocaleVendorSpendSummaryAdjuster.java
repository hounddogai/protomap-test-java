package com.acme.finance.spendctl.vendorspend.draft;

import java.util.Map;

public record LocaleVendorSpendSummaryAdjuster(Map<String, Double> factors) implements VendorSpendSummaryFactor {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(VendorSpendSummary item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
