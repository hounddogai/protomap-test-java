package com.acme.finance.investor.commitment.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCommitmentProfileAdjuster(double step) implements CommitmentProfileFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CommitmentProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}
