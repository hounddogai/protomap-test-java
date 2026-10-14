package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.kit.flags.Registry;

public record FlaggedWeightedRemeasurementLedgerAdjuster(
        Registry flags,
        String flag,
        double percent) implements WeightedRemeasurementLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(WeightedRemeasurementLedger item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
