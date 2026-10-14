package com.acme.finance.spendctl.vendorspend.summary;

import java.util.Map;

public record UnitVendorSpendAssignmentAdjuster(Map<String, Double> factors) implements VendorSpendAssignmentAdjuster {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(VendorSpendAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
