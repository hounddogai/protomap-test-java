package com.acme.finance.closeops.consolidation.snapshot;

public record MinimumScheduledConsolidationClaimAdjuster(
        double minimum) implements ScheduledConsolidationClaimModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledConsolidationClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
