package com.acme.finance.credit.covenant.notice;

public record MinimumTieredCovenantClaimAdjuster(double minimum) implements TieredCovenantClaimAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredCovenantClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
