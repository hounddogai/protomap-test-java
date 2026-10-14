package com.acme.finance.closeops.consolidation.segment;

public record CapConsolidationClaimAdjuster(double cap) implements ConsolidationClaimStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ConsolidationClaim item, double value) {
        return Math.min(value, cap);
    }
}
