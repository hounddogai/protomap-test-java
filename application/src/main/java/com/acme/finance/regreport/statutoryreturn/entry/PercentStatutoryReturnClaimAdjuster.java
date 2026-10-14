package com.acme.finance.regreport.statutoryreturn.entry;

public record PercentStatutoryReturnClaimAdjuster(double percent) implements StatutoryReturnClaimFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StatutoryReturnClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
