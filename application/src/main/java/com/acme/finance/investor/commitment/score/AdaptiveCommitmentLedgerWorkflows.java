package com.acme.finance.investor.commitment.score;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AdaptiveCommitmentLedgerWorkflows {
    private AdaptiveCommitmentLedgerWorkflows() {}

    public static AdaptiveCommitmentLedgerService newAdaptiveCommitmentLedgerService(AdaptiveCommitmentLedgerStore store, Clock clock, Registry flags) {
        return new AdaptiveCommitmentLedgerService(
                store,
                AdaptiveCommitmentLedgerRules.defaultAdaptiveCommitmentLedgerValidator(),
                clock,
                new ArrayList<>(),
                AdaptiveCommitmentLedgerEngines.defaultAdaptiveCommitmentLedgerEngine(flags));
    }
}
