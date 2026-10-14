package com.acme.finance.investor.commitment.score;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCommitmentCycleAdjuster(double step) implements CommitmentCycleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CommitmentCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
