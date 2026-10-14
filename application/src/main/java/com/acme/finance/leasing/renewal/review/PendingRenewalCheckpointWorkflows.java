package com.acme.finance.leasing.renewal.review;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingRenewalCheckpointWorkflows {
    private PendingRenewalCheckpointWorkflows() {}

    public static PendingRenewalCheckpointManager newPendingRenewalCheckpointManager(PendingRenewalCheckpointStore store, Clock clock) {
        return new PendingRenewalCheckpointManager(
                store,
                PendingRenewalCheckpointRules.defaultPendingRenewalCheckpointValidator(),
                clock,
                new ArrayList<>());
    }
}
