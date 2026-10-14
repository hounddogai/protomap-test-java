package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPlanVersionBaselineAdjuster(
        Registry flags,
        String flag,
        double percent) implements PlanVersionBaselineStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PlanVersionBaseline item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
