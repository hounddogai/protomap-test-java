package com.acme.finance.credit.covenant.mapping;

public record PercentTieredCovenantScoreAdjuster(double percent) implements TieredCovenantScoreModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredCovenantScore item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
