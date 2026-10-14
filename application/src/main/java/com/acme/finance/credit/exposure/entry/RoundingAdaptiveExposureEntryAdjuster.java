package com.acme.finance.credit.exposure.entry;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveExposureEntryAdjuster(double step) implements AdaptiveExposureEntryAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveExposureEntry item, double value) {
        return Numbers.roundTo(value, step);
    }
}
