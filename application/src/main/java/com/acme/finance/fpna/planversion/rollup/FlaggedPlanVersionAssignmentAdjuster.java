package com.acme.finance.fpna.planversion.rollup;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPlanVersionAssignmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements PlanVersionAssignmentModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PlanVersionAssignment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
