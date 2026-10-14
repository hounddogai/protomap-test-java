package com.acme.finance.investor.capitalcall.tier;

public record PercentCapitalCallMappingAdjuster(double percent) implements CapitalCallMappingFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CapitalCallMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
