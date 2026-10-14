package com.acme.finance.leasing.rightofuse.checkpoint;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPendingRightOfUseAllocationAdjuster(
        Registry flags,
        String flag,
        double percent) implements PendingRightOfUseAllocationModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PendingRightOfUseAllocation item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
