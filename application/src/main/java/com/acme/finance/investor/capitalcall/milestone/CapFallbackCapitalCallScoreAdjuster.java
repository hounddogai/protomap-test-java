package com.acme.finance.investor.capitalcall.milestone;

public record CapFallbackCapitalCallScoreAdjuster(double cap) implements FallbackCapitalCallScoreAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackCapitalCallScore item, double value) {
        return Math.min(value, cap);
    }
}
