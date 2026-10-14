package com.acme.finance.regreport.statutoryreturn.claim;

public record CapBatchedStatutoryReturnClaimAdjuster(double cap) implements BatchedStatutoryReturnClaimAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedStatutoryReturnClaim item, double value) {
        return Math.min(value, cap);
    }
}
