package com.acme.finance.cashmgmt.pool.poolbudget;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLegacyPoolPlanAdjuster(
        Registry flags,
        String flag,
        double percent) implements LegacyPoolPlanAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LegacyPoolPlan item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
