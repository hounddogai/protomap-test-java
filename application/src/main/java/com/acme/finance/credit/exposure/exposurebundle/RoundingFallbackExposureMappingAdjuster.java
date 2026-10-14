package com.acme.finance.credit.exposure.exposurebundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackExposureMappingAdjuster(double step) implements FallbackExposureMappingModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackExposureMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
