package com.acme.finance.credit.limitbreach.agreement;

public record MinimumLimitBreachCheckpointAdjuster(double minimum) implements LimitBreachCheckpointModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LimitBreachCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
