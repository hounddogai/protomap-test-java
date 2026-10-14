package com.acme.finance.spendctl.vendorspend.window;

public record PercentBatchedVendorSpendScheduleAdjuster(double percent) implements BatchedVendorSpendScheduleFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedVendorSpendSchedule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
