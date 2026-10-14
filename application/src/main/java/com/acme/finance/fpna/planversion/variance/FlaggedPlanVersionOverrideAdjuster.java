package com.acme.finance.fpna.planversion.variance;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPlanVersionOverrideAdjuster(
        Registry flags,
        String flag,
        double percent) implements PlanVersionOverrideModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PlanVersionOverride item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
