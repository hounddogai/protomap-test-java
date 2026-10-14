package com.acme.finance.regreport.statutoryreturn.entry;

public record MinimumStatutoryReturnClaimAdjuster(double minimum) implements StatutoryReturnClaimFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StatutoryReturnClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
