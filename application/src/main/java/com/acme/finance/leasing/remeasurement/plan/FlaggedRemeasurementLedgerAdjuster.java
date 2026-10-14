package com.acme.finance.leasing.remeasurement.plan;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRemeasurementLedgerAdjuster(
        Registry flags,
        String flag,
        double percent) implements RemeasurementLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RemeasurementLedger item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
