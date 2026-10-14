package com.acme.finance.closeops.elimination.draft;

public record MinimumEliminationDraftAdjuster(double minimum) implements EliminationDraftStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(EliminationDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
