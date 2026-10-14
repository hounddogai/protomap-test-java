package com.acme.finance.closeops.consolidation.snapshot;

public record CapScheduledConsolidationClaimAdjuster(double cap) implements ScheduledConsolidationClaimModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledConsolidationClaim item, double value) {
        return Math.min(value, cap);
    }
}
