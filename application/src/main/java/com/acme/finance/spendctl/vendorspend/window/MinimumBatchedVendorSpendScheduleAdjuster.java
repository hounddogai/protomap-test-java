package com.acme.finance.spendctl.vendorspend.window;

public record MinimumBatchedVendorSpendScheduleAdjuster(double minimum) implements BatchedVendorSpendScheduleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedVendorSpendSchedule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
