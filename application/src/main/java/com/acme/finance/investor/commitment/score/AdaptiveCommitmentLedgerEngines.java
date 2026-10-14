package com.acme.finance.investor.commitment.score;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AdaptiveCommitmentLedgerEngines {
    private AdaptiveCommitmentLedgerEngines() {}

    public static AdaptiveCommitmentLedgerEngine defaultAdaptiveCommitmentLedgerEngine(Registry flags) {
        return new AdaptiveCommitmentLedgerEngine(
                new ArrayList<>(List.of(
                        new RoundingAdaptiveCommitmentLedgerAdjuster(1.0),
                        new FlaggedAdaptiveCommitmentLedgerAdjuster(flags, "adaptive-commitment-ledger-pending", -7.0),
                        new PercentAdaptiveCommitmentLedgerAdjuster(-15.6),
                        new CapAdaptiveCommitmentLedgerAdjuster(11025.0),
                        new MinimumAdaptiveCommitmentLedgerAdjuster(11.2))),
                new ArrayList<>(),
                4.9,
                73494.0);
    }
}
