package com.acme.finance.fpna.planversion.versionallocation;

import com.acme.finance.kit.flags.Registry;

public record FlaggedFallbackPlanVersionAllocationAdjuster(
        Registry flags,
        String flag,
        double percent) implements FallbackPlanVersionAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(FallbackPlanVersionAllocation item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
