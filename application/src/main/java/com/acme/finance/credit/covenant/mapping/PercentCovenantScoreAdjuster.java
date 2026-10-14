package com.acme.finance.credit.covenant.mapping;

public record PercentCovenantScoreAdjuster(double percent) implements CovenantScoreModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CovenantScore item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
