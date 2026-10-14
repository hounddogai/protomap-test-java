package com.acme.finance.credit.covenant.notice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredCovenantClaimAdjuster(double step) implements TieredCovenantClaimAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredCovenantClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
