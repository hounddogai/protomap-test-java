package com.acme.finance.spendctl.spendlimit.rule;

import com.acme.finance.kit.flags.Registry;

public record FlaggedSpendLimitScheduleAdjuster(
        Registry flags,
        String flag,
        double percent) implements SpendLimitScheduleFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(SpendLimitSchedule item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
