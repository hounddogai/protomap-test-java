package com.acme.finance.credit.exposure.overrideitem;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPendingExposureRollupAdjuster(
        Registry flags,
        String flag,
        double percent) implements PendingExposureRollupAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PendingExposureRollup item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
