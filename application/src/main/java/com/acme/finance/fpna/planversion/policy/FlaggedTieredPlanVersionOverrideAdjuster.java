package com.acme.finance.fpna.planversion.policy;

import com.acme.finance.kit.flags.Registry;

public record FlaggedTieredPlanVersionOverrideAdjuster(
        Registry flags,
        String flag,
        double percent) implements TieredPlanVersionOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(TieredPlanVersionOverride item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
