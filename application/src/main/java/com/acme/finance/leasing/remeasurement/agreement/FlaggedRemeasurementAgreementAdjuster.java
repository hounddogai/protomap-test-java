package com.acme.finance.leasing.remeasurement.agreement;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRemeasurementAgreementAdjuster(
        Registry flags,
        String flag,
        double percent) implements RemeasurementAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RemeasurementAgreement item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
