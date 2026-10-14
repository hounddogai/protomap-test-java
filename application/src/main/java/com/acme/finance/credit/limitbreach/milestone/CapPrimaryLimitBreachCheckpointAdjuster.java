package com.acme.finance.credit.limitbreach.milestone;

public record CapPrimaryLimitBreachCheckpointAdjuster(double cap) implements PrimaryLimitBreachCheckpointFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryLimitBreachCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}
