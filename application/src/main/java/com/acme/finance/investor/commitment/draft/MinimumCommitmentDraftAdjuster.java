package com.acme.finance.investor.commitment.draft;

public record MinimumCommitmentDraftAdjuster(double minimum) implements CommitmentDraftFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CommitmentDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
