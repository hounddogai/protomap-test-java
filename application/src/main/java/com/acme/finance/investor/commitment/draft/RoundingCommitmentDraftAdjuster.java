package com.acme.finance.investor.commitment.draft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCommitmentDraftAdjuster(double step) implements CommitmentDraftFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CommitmentDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
