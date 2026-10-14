package com.acme.finance.spendctl.vendorspend.schedule;

public record VendorSpendScheduleCostOffsetAdjuster(double weight) implements VendorSpendScheduleModifier {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(VendorSpendSchedule item, double value) {
        return value + item.getCost() * weight;
    }
}
