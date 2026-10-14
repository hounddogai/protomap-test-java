package com.acme.finance.credit.exposure.threshold;

import com.acme.finance.kit.flags.Registry;

public record FlaggedExposureNoticeAdjuster(
        Registry flags,
        String flag,
        double percent) implements ExposureNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ExposureNotice item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
