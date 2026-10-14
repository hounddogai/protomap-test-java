package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PendingCommitmentWindowWorkflows {
    private PendingCommitmentWindowWorkflows() {}

    public static PendingCommitmentWindowCoordinator newPendingCommitmentWindowCoordinator(PendingCommitmentWindowStore store, Clock clock, Registry flags) {
        return new PendingCommitmentWindowCoordinator(
                store,
                PendingCommitmentWindowRules.defaultPendingCommitmentWindowValidator(),
                clock,
                new ArrayList<>(),
                PendingCommitmentWindowEngines.defaultPendingCommitmentWindowEngine(flags));
    }
}
