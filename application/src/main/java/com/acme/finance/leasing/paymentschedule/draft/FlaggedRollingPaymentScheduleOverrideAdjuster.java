package com.acme.finance.leasing.paymentschedule.draft;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRollingPaymentScheduleOverrideAdjuster(
        Registry flags,
        String flag,
        double percent) implements RollingPaymentScheduleOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RollingPaymentScheduleOverride item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
