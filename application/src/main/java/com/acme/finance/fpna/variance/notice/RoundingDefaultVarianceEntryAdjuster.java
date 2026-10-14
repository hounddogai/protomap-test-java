package com.acme.finance.fpna.variance.notice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultVarianceEntryAdjuster(double step) implements DefaultVarianceEntryStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultVarianceEntry item, double value) {
        return Numbers.roundTo(value, step);
    }
}
