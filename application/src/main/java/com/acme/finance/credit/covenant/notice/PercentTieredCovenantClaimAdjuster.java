package com.acme.finance.credit.covenant.notice;

public record PercentTieredCovenantClaimAdjuster(double percent) implements TieredCovenantClaimAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredCovenantClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
