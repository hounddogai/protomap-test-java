package com.acme.finance.investor.allocation.entry;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAllocationEntryAdjuster(
        Registry flags,
        String flag,
        double percent) implements AllocationEntryAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AllocationEntry item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
