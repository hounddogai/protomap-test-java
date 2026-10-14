package com.acme.finance.credit.exposure.snapshot;

import com.acme.finance.kit.flags.Registry;

public record FlaggedExposureSnapshotAdjuster(
        Registry flags,
        String flag,
        double percent) implements ExposureSnapshotStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ExposureSnapshot item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
