package com.acme.finance.closeops.elimination.draft;

public record CapEliminationDraftAdjuster(double cap) implements EliminationDraftStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(EliminationDraft item, double value) {
        return Math.min(value, cap);
    }
}
