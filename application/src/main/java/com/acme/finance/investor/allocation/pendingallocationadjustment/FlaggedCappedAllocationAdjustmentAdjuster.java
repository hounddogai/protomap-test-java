package com.acme.finance.investor.allocation.pendingallocationadjustment;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCappedAllocationAdjustmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements CappedAllocationAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CappedAllocationAdjustment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
