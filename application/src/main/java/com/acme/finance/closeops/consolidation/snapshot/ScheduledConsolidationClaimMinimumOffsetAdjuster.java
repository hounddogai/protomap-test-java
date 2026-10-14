package com.acme.finance.closeops.consolidation.snapshot;

public record ScheduledConsolidationClaimMinimumOffsetAdjuster(
        double weight) implements ScheduledConsolidationClaimModifier {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(ScheduledConsolidationClaim item, double value) {
        return value + item.getMinimum() * weight;
    }
}
