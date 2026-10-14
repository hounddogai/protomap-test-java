package com.acme.finance.leasing.remeasurement.overrideitem;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRemeasurementOverrideAdjuster(
        Registry flags,
        String flag,
        double percent) implements RemeasurementOverrideFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RemeasurementOverride item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
