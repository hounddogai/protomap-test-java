package com.acme.finance.credit.exposure.forecast;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingExposureEntryAdjuster(double step) implements ExposureEntryFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ExposureEntry item, double value) {
        return Numbers.roundTo(value, step);
    }
}
