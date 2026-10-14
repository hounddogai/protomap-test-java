package com.acme.finance.investor.commitment.score;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAdaptiveCommitmentLedgerAdjuster(
        Registry flags,
        String flag,
        double percent) implements AdaptiveCommitmentLedgerModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AdaptiveCommitmentLedger item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
