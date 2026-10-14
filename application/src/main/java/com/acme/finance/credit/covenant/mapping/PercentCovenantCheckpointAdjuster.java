package com.acme.finance.credit.covenant.mapping;

public record PercentCovenantCheckpointAdjuster(double percent) implements CovenantCheckpointModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CovenantCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
