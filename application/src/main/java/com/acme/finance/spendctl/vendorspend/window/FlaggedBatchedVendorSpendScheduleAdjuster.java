package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.kit.flags.Registry;

public record FlaggedBatchedVendorSpendScheduleAdjuster(
        Registry flags,
        String flag,
        double percent) implements BatchedVendorSpendScheduleFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(BatchedVendorSpendSchedule item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
