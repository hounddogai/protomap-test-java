package com.acme.finance.closeops.periodclose.window;

public record PeriodCloseExceptionAttemptsOffsetAdjuster(double weight) implements PeriodCloseExceptionStep {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(PeriodCloseException item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
