package com.acme.finance.taxops.taxreturn.batch;

public record MinimumCappedTaxReturnCheckpointAdjuster(double minimum) implements CappedTaxReturnCheckpointFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedTaxReturnCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
