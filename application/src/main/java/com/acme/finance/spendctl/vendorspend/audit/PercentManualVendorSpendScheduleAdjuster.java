package com.acme.finance.spendctl.vendorspend.audit;

public record PercentManualVendorSpendScheduleAdjuster(double percent) implements ManualVendorSpendScheduleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualVendorSpendSchedule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
