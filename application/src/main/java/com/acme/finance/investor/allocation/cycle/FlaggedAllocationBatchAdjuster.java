package com.acme.finance.investor.allocation.cycle;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAllocationBatchAdjuster(
        Registry flags,
        String flag,
        double percent) implements AllocationBatchFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AllocationBatch item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
