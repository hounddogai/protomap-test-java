package com.acme.finance.investor.commitment.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCommitmentLedgerAdjuster(double step) implements CommitmentLedgerStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CommitmentLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}
