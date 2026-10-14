package com.acme.finance.taxops.taxreturn.audit;

public record MinimumTaxReturnCheckpointAdjuster(double minimum) implements TaxReturnCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxReturnCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
