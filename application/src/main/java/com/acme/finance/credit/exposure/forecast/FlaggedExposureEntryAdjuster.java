package com.acme.finance.credit.exposure.forecast;

import com.acme.finance.kit.flags.Registry;

public record FlaggedExposureEntryAdjuster(Registry flags, String flag, double percent) implements ExposureEntryFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ExposureEntry item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
