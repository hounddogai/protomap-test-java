package com.acme.finance.credit.limitbreach.snapshot;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLimitBreachSnapshotAdjuster(
        Registry flags,
        String flag,
        double percent) implements LimitBreachSnapshotFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LimitBreachSnapshot item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
