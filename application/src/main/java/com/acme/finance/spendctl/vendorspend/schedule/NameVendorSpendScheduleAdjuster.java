package com.acme.finance.spendctl.vendorspend.schedule;

import java.util.Map;

public record NameVendorSpendScheduleAdjuster(Map<String, Double> factors) implements VendorSpendScheduleModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(VendorSpendSchedule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
