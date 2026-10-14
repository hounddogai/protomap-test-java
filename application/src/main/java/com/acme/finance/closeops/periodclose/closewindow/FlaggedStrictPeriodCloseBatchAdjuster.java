package com.acme.finance.closeops.periodclose.closewindow;

import com.acme.finance.kit.flags.Registry;

public record FlaggedStrictPeriodCloseBatchAdjuster(
        Registry flags,
        String flag,
        double percent) implements StrictPeriodCloseBatchAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(StrictPeriodCloseBatch item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
