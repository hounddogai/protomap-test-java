package com.acme.finance.spendctl.vendorspend.audit;

public record ManualVendorSpendScheduleInterestRateOffsetAdjuster(
        double weight) implements ManualVendorSpendScheduleModifier {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(ManualVendorSpendSchedule item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
