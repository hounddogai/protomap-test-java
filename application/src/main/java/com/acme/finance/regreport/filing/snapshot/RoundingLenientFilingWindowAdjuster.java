package com.acme.finance.regreport.filing.snapshot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientFilingWindowAdjuster(double step) implements LenientFilingWindowAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientFilingWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
