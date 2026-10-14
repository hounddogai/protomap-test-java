package com.acme.finance.credit.exposure.entry;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredExposureQuotaAdjuster(double step) implements TieredExposureQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredExposureQuota item, double value) {
        return Numbers.roundTo(value, step);
    }
}
