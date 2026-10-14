package com.acme.finance.credit.covenant.mapping;

public record CapCovenantMappingAdjuster(double cap) implements CovenantMappingAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CovenantMapping item, double value) {
        return Math.min(value, cap);
    }
}
