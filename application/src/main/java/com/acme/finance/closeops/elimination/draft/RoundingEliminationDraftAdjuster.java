package com.acme.finance.closeops.elimination.draft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingEliminationDraftAdjuster(double step) implements EliminationDraftStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(EliminationDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
