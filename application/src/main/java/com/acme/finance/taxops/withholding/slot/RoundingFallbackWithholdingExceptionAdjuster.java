package com.acme.finance.taxops.withholding.slot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackWithholdingExceptionAdjuster(double step) implements FallbackWithholdingExceptionStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackWithholdingException item, double value) {
        return Numbers.roundTo(value, step);
    }
}
