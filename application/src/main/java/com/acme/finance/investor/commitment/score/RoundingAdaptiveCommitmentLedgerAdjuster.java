package com.acme.finance.investor.commitment.score;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveCommitmentLedgerAdjuster(double step) implements AdaptiveCommitmentLedgerModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveCommitmentLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}
