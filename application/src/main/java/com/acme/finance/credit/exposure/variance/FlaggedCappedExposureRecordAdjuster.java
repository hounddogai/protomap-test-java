package com.acme.finance.credit.exposure.variance;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCappedExposureRecordAdjuster(
        Registry flags,
        String flag,
        double percent) implements CappedExposureRecordStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CappedExposureRecord item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
