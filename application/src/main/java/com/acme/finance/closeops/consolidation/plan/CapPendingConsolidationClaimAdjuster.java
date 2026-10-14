package com.acme.finance.closeops.consolidation.plan;

public record CapPendingConsolidationClaimAdjuster(double cap) implements PendingConsolidationClaimFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingConsolidationClaim item, double value) {
        return Math.min(value, cap);
    }
}
