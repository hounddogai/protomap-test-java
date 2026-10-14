package com.acme.finance.investor.capitalcall.manifest;

public record CapCapitalCallTargetAdjuster(double cap) implements CapitalCallTargetFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CapitalCallTarget item, double value) {
        return Math.min(value, cap);
    }
}
