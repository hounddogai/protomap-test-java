package com.acme.finance.credit.limitbreach.milestone;

public record MinimumPrimaryLimitBreachCheckpointAdjuster(
        double minimum) implements PrimaryLimitBreachCheckpointFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryLimitBreachCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
