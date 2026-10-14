package com.acme.finance.credit.exposure.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingExposureExceptionAdjuster(double step) implements ExposureExceptionFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ExposureException item, double value) {
        return Numbers.roundTo(value, step);
    }
}
