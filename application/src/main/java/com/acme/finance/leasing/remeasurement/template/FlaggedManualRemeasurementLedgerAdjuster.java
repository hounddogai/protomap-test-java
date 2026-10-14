package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.kit.flags.Registry;

public record FlaggedManualRemeasurementLedgerAdjuster(
        Registry flags,
        String flag,
        double percent) implements ManualRemeasurementLedgerFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ManualRemeasurementLedger item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
