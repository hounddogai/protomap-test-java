package com.acme.finance.regreport.statutoryreturn.returnestimate;

public record MinimumStatutoryReturnRecordAdjuster(double minimum) implements StatutoryReturnRecordFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StatutoryReturnRecord item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
