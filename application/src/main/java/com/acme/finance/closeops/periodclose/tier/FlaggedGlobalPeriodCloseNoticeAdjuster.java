package com.acme.finance.closeops.periodclose.tier;

import com.acme.finance.kit.flags.Registry;

public record FlaggedGlobalPeriodCloseNoticeAdjuster(
        Registry flags,
        String flag,
        double percent) implements GlobalPeriodCloseNoticeStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(GlobalPeriodCloseNotice item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
