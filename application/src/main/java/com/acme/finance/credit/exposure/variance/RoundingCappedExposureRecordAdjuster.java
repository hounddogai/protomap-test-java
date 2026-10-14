package com.acme.finance.credit.exposure.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedExposureRecordAdjuster(double step) implements CappedExposureRecordStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedExposureRecord item, double value) {
        return Numbers.roundTo(value, step);
    }
}
