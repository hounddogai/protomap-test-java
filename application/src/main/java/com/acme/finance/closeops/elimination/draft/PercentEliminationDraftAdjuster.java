package com.acme.finance.closeops.elimination.draft;

public record PercentEliminationDraftAdjuster(double percent) implements EliminationDraftStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(EliminationDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
