package com.acme.finance.fpna.planversion.versionthreshold;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPlanVersionProfileAdjuster(
        Registry flags,
        String flag,
        double percent) implements PlanVersionProfileModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PlanVersionProfile item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
