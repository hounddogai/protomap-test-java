package com.acme.finance.regreport.statutoryreturn.claim;

public record MinimumBatchedStatutoryReturnClaimAdjuster(
        double minimum) implements BatchedStatutoryReturnClaimAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedStatutoryReturnClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
