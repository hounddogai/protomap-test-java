package com.acme.finance.credit.exposure.overrideitem;

import com.acme.finance.kit.flags.Registry;

public record FlaggedExposureTemplateAdjuster(
        Registry flags,
        String flag,
        double percent) implements ExposureTemplateAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ExposureTemplate item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
