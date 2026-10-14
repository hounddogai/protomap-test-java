package com.acme.finance.closeops.periodclose.recorditem;

import com.acme.finance.kit.flags.Registry;

public record FlaggedStrictPeriodCloseSummaryAdjuster(
        Registry flags,
        String flag,
        double percent) implements StrictPeriodCloseSummaryStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(StrictPeriodCloseSummary item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
