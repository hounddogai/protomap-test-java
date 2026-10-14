package com.acme.finance.credit.exposure.exposuresegment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalExposureEntryAdjuster(double step) implements GlobalExposureEntryModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalExposureEntry item, double value) {
        return Numbers.roundTo(value, step);
    }
}
