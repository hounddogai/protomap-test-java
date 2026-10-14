package com.acme.finance.credit.exposure.exposurebundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingExposureProfileAdjuster(double step) implements ExposureProfileAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ExposureProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}
