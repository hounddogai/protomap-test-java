package com.acme.finance.investor.commitment.draft;

public record PercentCommitmentDraftAdjuster(double percent) implements CommitmentDraftFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CommitmentDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
