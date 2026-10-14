package com.acme.finance.investor.allocation.assignment;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAllocationBundleAdjuster(
        Registry flags,
        String flag,
        double percent) implements AllocationBundleAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AllocationBundle item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
