package com.acme.finance.spendctl.purchasecard.schedule;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPrimaryPurchaseCardScheduleAdjuster(
        Registry flags,
        String flag,
        double percent) implements PrimaryPurchaseCardScheduleFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PrimaryPurchaseCardSchedule item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
