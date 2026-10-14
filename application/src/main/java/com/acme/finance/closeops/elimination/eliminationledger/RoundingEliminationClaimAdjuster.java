package com.acme.finance.closeops.elimination.eliminationledger;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingEliminationClaimAdjuster(double step) implements EliminationClaimAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(EliminationClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
