package com.acme.finance.closeops.periodclose.window;

public record PercentPeriodCloseExceptionAdjuster(double percent) implements PeriodCloseExceptionStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PeriodCloseException item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
