package com.acme.finance.credit.exposure.exposuresnapshot;

import com.acme.finance.kit.flags.Registry;

public record FlaggedScheduledExposureSnapshotAdjuster(
        Registry flags,
        String flag,
        double percent) implements ScheduledExposureSnapshotModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ScheduledExposureSnapshot item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
