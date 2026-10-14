package com.acme.finance.credit.exposure.group;

import com.acme.finance.kit.flags.Registry;

public record FlaggedExposureGroupAdjuster(
        Registry flags,
        String flag,
        double percent) implements ExposureGroupAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ExposureGroup item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
