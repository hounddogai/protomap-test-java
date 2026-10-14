package com.acme.finance.investor.commitment.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCommitmentWindowAdjuster(double step) implements CommitmentWindowStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CommitmentWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
