package com.acme.finance.investor.allocation.claim;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCappedAllocationSnapshotAdjuster(
        Registry flags,
        String flag,
        double percent) implements CappedAllocationSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CappedAllocationSnapshot item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
