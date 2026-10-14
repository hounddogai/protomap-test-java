package com.acme.finance.spendctl.vendorspend.reservation;

import java.util.Map;

public record SourcePrimaryVendorSpendRollupAdjuster(
        Map<String, Double> factors) implements PrimaryVendorSpendRollupFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(PrimaryVendorSpendRollup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
