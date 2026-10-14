package com.acme.finance.investor.commitment.milestone;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCommitmentMappingAdjuster(double step) implements CommitmentMappingModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CommitmentMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
