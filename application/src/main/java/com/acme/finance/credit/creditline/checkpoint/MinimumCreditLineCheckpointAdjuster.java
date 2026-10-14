package com.acme.finance.credit.creditline.checkpoint;

public record MinimumCreditLineCheckpointAdjuster(double minimum) implements CreditLineCheckpointModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CreditLineCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
