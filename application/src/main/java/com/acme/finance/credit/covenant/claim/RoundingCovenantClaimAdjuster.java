package com.acme.finance.credit.covenant.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCovenantClaimAdjuster(double step) implements CovenantClaimStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CovenantClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
