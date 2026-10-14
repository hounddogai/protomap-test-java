package com.acme.finance.credit.limitbreach.breachsnapshot;

import com.acme.finance.kit.flags.Registry;

public record FlaggedManualLimitBreachSnapshotAdjuster(
        Registry flags,
        String flag,
        double percent) implements ManualLimitBreachSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ManualLimitBreachSnapshot item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
