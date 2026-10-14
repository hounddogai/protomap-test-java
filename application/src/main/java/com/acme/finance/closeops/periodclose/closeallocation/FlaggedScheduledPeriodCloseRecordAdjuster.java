package com.acme.finance.closeops.periodclose.closeallocation;

import com.acme.finance.kit.flags.Registry;

public record FlaggedScheduledPeriodCloseRecordAdjuster(
        Registry flags,
        String flag,
        double percent) implements ScheduledPeriodCloseRecordStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ScheduledPeriodCloseRecord item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
