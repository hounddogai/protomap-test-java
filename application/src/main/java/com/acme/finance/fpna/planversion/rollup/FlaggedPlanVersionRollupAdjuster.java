package com.acme.finance.fpna.planversion.rollup;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPlanVersionRollupAdjuster(
        Registry flags,
        String flag,
        double percent) implements PlanVersionRollupFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PlanVersionRollup item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
