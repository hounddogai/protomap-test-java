package com.acme.finance.spendctl.vendorspend.audit;

import java.util.List;

public record TieredManualVendorSpendScheduleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ManualVendorSpendScheduleModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ManualVendorSpendSchedule item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
