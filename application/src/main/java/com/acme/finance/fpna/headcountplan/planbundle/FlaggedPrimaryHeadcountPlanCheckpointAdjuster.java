package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPrimaryHeadcountPlanCheckpointAdjuster(
        Registry flags,
        String flag,
        double percent) implements PrimaryHeadcountPlanCheckpointStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PrimaryHeadcountPlanCheckpoint item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
