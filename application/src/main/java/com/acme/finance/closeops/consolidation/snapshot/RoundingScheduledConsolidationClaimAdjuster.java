package com.acme.finance.closeops.consolidation.snapshot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledConsolidationClaimAdjuster(double step) implements ScheduledConsolidationClaimModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledConsolidationClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
