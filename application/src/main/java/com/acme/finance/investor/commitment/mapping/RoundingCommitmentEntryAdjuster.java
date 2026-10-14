package com.acme.finance.investor.commitment.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCommitmentEntryAdjuster(double step) implements CommitmentEntryStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CommitmentEntry item, double value) {
        return Numbers.roundTo(value, step);
    }
}
