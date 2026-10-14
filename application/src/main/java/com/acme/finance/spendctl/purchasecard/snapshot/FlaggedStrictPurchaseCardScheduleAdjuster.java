package com.acme.finance.spendctl.purchasecard.snapshot;

import com.acme.finance.kit.flags.Registry;

public record FlaggedStrictPurchaseCardScheduleAdjuster(
        Registry flags,
        String flag,
        double percent) implements StrictPurchaseCardScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(StrictPurchaseCardSchedule item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
