package com.acme.finance.closeops.consolidation.allocation;

import com.acme.finance.kit.flags.Registry;

public record FlaggedScheduledConsolidationAllocationAdjuster(
        Registry flags,
        String flag,
        double percent) implements ScheduledConsolidationAllocationFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ScheduledConsolidationAllocation item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
