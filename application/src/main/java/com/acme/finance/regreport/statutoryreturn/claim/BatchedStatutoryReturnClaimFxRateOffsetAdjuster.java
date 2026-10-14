package com.acme.finance.regreport.statutoryreturn.claim;

public record BatchedStatutoryReturnClaimFxRateOffsetAdjuster(
        double weight) implements BatchedStatutoryReturnClaimAdjuster {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(BatchedStatutoryReturnClaim item, double value) {
        return value + item.getFxRate() * weight;
    }
}
