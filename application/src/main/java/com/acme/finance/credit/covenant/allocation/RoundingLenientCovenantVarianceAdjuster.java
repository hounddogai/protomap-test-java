package com.acme.finance.credit.covenant.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientCovenantVarianceAdjuster(double step) implements LenientCovenantVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientCovenantVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
