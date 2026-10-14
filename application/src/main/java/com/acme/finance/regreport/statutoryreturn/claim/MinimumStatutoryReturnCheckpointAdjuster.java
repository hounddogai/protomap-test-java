package com.acme.finance.regreport.statutoryreturn.claim;

public record MinimumStatutoryReturnCheckpointAdjuster(double minimum) implements StatutoryReturnCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StatutoryReturnCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
