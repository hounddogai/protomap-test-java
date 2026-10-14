package com.acme.finance.cashmgmt.cashposition.checkpoint;

import com.acme.finance.kit.flags.Registry;

public record FlaggedScheduledCashPositionCheckpointAdjuster(
        Registry flags,
        String flag,
        double percent) implements ScheduledCashPositionCheckpointModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ScheduledCashPositionCheckpoint item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
