package com.acme.finance.revrec.deferral.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingDeferralCheckpointWorkflows {
    private PendingDeferralCheckpointWorkflows() {}

    public static PendingDeferralCheckpointManager newPendingDeferralCheckpointManager(PendingDeferralCheckpointStore store, Clock clock) {
        return new PendingDeferralCheckpointManager(
                store,
                PendingDeferralCheckpointRules.defaultPendingDeferralCheckpointValidator(),
                clock,
                new ArrayList<>(),
                PendingDeferralCheckpointEngines.defaultPendingDeferralCheckpointEngine());
    }
}
