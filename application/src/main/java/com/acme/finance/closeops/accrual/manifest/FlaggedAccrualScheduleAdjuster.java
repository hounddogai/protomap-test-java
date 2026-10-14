package com.acme.finance.closeops.accrual.manifest;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAccrualScheduleAdjuster(
        Registry flags,
        String flag,
        double percent) implements AccrualScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AccrualSchedule item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
