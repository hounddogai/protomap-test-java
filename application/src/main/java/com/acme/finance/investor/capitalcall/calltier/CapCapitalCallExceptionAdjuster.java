package com.acme.finance.investor.capitalcall.calltier;

public record CapCapitalCallExceptionAdjuster(double cap) implements CapitalCallExceptionStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CapitalCallException item, double value) {
        return Math.min(value, cap);
    }
}
