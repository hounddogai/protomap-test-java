package com.acme.finance.spendctl.vendorspend.rollup;

import java.util.Map;

public record LabelPrimaryVendorSpendSlotAdjuster(Map<String, Double> factors) implements PrimaryVendorSpendSlotStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PrimaryVendorSpendSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
