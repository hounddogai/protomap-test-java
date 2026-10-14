package com.acme.finance.fpna.allocation.rollup;

import com.acme.finance.kit.flags.Registry;

public record FlaggedManualAllocationOverrideAdjuster(
        Registry flags,
        String flag,
        double percent) implements ManualAllocationOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ManualAllocationOverride item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
