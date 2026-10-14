package com.acme.finance.closeops.consolidation.consolidationrule;

public record ConsolidationDraftRateOffsetAdjuster(double weight) implements ConsolidationDraftStep {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(ConsolidationDraft item, double value) {
        return value + item.getRate() * weight;
    }
}
