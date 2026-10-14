package com.acme.finance.spendctl.vendorspend.schedule;

import java.util.List;

public record TieredVendorSpendScheduleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements VendorSpendScheduleModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(VendorSpendSchedule item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
