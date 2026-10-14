package com.acme.finance.closeops.elimination.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedEliminationClaimAdjuster(double step) implements CappedEliminationClaimAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedEliminationClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
