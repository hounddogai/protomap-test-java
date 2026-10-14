package com.acme.finance.credit.exposure.budget;

import com.acme.finance.kit.flags.Registry;

public record FlaggedTieredExposureBundleAdjuster(
        Registry flags,
        String flag,
        double percent) implements TieredExposureBundleStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(TieredExposureBundle item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
