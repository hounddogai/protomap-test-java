package com.acme.finance.credit.exposure.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingExposureQuotaAdjuster(double step) implements ExposureQuotaModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ExposureQuota item, double value) {
        return Numbers.roundTo(value, step);
    }
}
