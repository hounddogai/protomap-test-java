package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRemeasurementPlanAdjuster(
        Registry flags,
        String flag,
        double percent) implements RemeasurementPlanStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RemeasurementPlan item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
