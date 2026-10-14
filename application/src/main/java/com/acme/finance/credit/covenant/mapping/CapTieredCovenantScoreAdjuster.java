package com.acme.finance.credit.covenant.mapping;

public record CapTieredCovenantScoreAdjuster(double cap) implements TieredCovenantScoreModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredCovenantScore item, double value) {
        return Math.min(value, cap);
    }
}
