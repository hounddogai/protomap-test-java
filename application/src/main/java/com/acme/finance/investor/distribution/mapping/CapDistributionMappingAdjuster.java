package com.acme.finance.investor.distribution.mapping;

public record CapDistributionMappingAdjuster(double cap) implements DistributionMappingModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DistributionMapping item, double value) {
        return Math.min(value, cap);
    }
}
