package com.acme.finance.credit.covenant.threshold;

public record PercentLegacyCovenantScoreAdjuster(double percent) implements LegacyCovenantScoreAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyCovenantScore item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
