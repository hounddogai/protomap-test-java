package com.acme.finance.fpna.driver.summary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveDriverWindowAdjuster(double step) implements AdaptiveDriverWindowAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveDriverWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
