package com.acme.finance.credit.covenant.mapping;

public record CapCovenantScoreAdjuster(double cap) implements CovenantScoreModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CovenantScore item, double value) {
        return Math.min(value, cap);
    }
}
