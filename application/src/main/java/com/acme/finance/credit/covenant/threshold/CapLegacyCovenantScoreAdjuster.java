package com.acme.finance.credit.covenant.threshold;

public record CapLegacyCovenantScoreAdjuster(double cap) implements LegacyCovenantScoreAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyCovenantScore item, double value) {
        return Math.min(value, cap);
    }
}
