package com.acme.finance.regreport.statutoryreturn.notice;

public record MinimumStatutoryReturnEntryAdjuster(double minimum) implements StatutoryReturnEntryAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StatutoryReturnEntry item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
