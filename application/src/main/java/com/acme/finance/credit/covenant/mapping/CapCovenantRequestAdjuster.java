package com.acme.finance.credit.covenant.mapping;

public record CapCovenantRequestAdjuster(double cap) implements CovenantRequestStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CovenantRequest item, double value) {
        return Math.min(value, cap);
    }
}
