package com.acme.finance.investor.commitment.score;

public record CapAdaptiveCommitmentLedgerAdjuster(double cap) implements AdaptiveCommitmentLedgerModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveCommitmentLedger item, double value) {
        return Math.min(value, cap);
    }
}
