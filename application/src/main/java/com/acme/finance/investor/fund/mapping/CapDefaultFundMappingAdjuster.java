package com.acme.finance.investor.fund.mapping;

public record CapDefaultFundMappingAdjuster(double cap) implements DefaultFundMappingStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultFundMapping item, double value) {
        return Math.min(value, cap);
    }
}
