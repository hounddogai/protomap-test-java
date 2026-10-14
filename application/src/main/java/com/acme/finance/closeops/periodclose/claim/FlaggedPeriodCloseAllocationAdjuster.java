package com.acme.finance.closeops.periodclose.claim;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPeriodCloseAllocationAdjuster(
        Registry flags,
        String flag,
        double percent) implements PeriodCloseAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PeriodCloseAllocation item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
