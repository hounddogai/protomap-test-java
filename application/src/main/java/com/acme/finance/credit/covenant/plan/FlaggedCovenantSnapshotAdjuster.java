package com.acme.finance.credit.covenant.plan;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCovenantSnapshotAdjuster(
        Registry flags,
        String flag,
        double percent) implements CovenantSnapshotModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CovenantSnapshot item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
