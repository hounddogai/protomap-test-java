package com.acme.finance.investor.capitalcall.calltier;

public record PercentCapitalCallExceptionAdjuster(double percent) implements CapitalCallExceptionStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CapitalCallException item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
