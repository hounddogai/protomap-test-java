package com.acme.finance.leasing.renewal.window;

public record MinimumRenewalCheckpointAdjuster(double minimum) implements RenewalCheckpointModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RenewalCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
