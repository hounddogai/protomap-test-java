package com.acme.finance.regreport.statutoryreturn.claim;

public record PercentBatchedStatutoryReturnClaimAdjuster(
        double percent) implements BatchedStatutoryReturnClaimAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedStatutoryReturnClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
