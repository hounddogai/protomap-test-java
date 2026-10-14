package com.acme.finance.spendctl.vendorspend.schedule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingVendorSpendScheduleAdjuster(double step) implements VendorSpendScheduleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(VendorSpendSchedule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
