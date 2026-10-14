package com.acme.finance.credit.exposure.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingExposureRollupAdjuster(double step) implements PendingExposureRollupAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingExposureRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
