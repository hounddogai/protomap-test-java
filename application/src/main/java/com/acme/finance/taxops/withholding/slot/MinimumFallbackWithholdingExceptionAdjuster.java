package com.acme.finance.taxops.withholding.slot;

public record MinimumFallbackWithholdingExceptionAdjuster(double minimum) implements FallbackWithholdingExceptionStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackWithholdingException item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
