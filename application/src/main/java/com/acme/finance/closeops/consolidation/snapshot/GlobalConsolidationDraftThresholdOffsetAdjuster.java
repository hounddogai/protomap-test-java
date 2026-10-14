package com.acme.finance.closeops.consolidation.snapshot;

public record GlobalConsolidationDraftThresholdOffsetAdjuster(double weight) implements GlobalConsolidationDraftStep {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(GlobalConsolidationDraft item, double value) {
        return value + item.getThreshold() * weight;
    }
}
