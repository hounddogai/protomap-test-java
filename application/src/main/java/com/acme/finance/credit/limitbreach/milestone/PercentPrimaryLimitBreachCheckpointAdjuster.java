package com.acme.finance.credit.limitbreach.milestone;

public record PercentPrimaryLimitBreachCheckpointAdjuster(
        double percent) implements PrimaryLimitBreachCheckpointFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryLimitBreachCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
