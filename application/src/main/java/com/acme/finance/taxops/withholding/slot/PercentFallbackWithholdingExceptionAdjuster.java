package com.acme.finance.taxops.withholding.slot;

public record PercentFallbackWithholdingExceptionAdjuster(double percent) implements FallbackWithholdingExceptionStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackWithholdingException item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
