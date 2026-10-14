package com.acme.finance.spendctl.vendorspend.window;

public record CapBatchedVendorSpendScheduleAdjuster(double cap) implements BatchedVendorSpendScheduleFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedVendorSpendSchedule item, double value) {
        return Math.min(value, cap);
    }
}
