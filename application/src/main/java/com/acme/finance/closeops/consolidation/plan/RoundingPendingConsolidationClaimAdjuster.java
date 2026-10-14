package com.acme.finance.closeops.consolidation.plan;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingConsolidationClaimAdjuster(double step) implements PendingConsolidationClaimFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingConsolidationClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
