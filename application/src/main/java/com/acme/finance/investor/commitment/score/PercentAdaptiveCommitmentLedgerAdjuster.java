package com.acme.finance.investor.commitment.score;

public record PercentAdaptiveCommitmentLedgerAdjuster(double percent) implements AdaptiveCommitmentLedgerModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveCommitmentLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
