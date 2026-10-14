package com.acme.finance.closeops.periodclose.summary;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPeriodCloseSummaryAdjuster(
        Registry flags,
        String flag,
        double percent) implements PeriodCloseSummaryFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PeriodCloseSummary item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
