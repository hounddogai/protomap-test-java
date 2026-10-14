package com.acme.finance.leasing.remeasurement.policy;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRemeasurementPolicyAdjuster(
        Registry flags,
        String flag,
        double percent) implements RemeasurementPolicyFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RemeasurementPolicy item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
