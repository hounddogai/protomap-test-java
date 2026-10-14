package com.acme.finance.investor.capitalcall.tier;

public record CapCapitalCallMappingAdjuster(double cap) implements CapitalCallMappingFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CapitalCallMapping item, double value) {
        return Math.min(value, cap);
    }
}
