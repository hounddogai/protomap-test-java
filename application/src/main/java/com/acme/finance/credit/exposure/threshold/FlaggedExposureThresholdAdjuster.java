package com.acme.finance.credit.exposure.threshold;

import com.acme.finance.kit.flags.Registry;

public record FlaggedExposureThresholdAdjuster(
        Registry flags,
        String flag,
        double percent) implements ExposureThresholdFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ExposureThreshold item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
