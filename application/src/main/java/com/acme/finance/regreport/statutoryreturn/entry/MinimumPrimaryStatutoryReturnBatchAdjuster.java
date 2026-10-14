package com.acme.finance.regreport.statutoryreturn.entry;

public record MinimumPrimaryStatutoryReturnBatchAdjuster(
        double minimum) implements PrimaryStatutoryReturnBatchModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryStatutoryReturnBatch item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
