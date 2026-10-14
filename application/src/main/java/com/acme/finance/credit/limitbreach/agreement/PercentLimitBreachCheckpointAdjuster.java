package com.acme.finance.credit.limitbreach.agreement;

public record PercentLimitBreachCheckpointAdjuster(double percent) implements LimitBreachCheckpointModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LimitBreachCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
