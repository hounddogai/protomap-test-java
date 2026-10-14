package com.acme.finance.investor.commitment.score;

public record MinimumAdaptiveCommitmentLedgerAdjuster(double minimum) implements AdaptiveCommitmentLedgerModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveCommitmentLedger item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
