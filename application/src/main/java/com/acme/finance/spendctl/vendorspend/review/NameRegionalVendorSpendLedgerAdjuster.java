package com.acme.finance.spendctl.vendorspend.review;

import java.util.Map;

public record NameRegionalVendorSpendLedgerAdjuster(
        Map<String, Double> factors) implements RegionalVendorSpendLedgerAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(RegionalVendorSpendLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
