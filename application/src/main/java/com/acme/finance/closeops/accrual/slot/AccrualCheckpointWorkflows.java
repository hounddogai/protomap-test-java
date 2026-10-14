package com.acme.finance.closeops.accrual.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AccrualCheckpointWorkflows {
    private AccrualCheckpointWorkflows() {}

    public static AccrualCheckpointManager newAccrualCheckpointManager(AccrualCheckpointStore store, Clock clock) {
        return new AccrualCheckpointManager(
                store,
                AccrualCheckpointRules.defaultAccrualCheckpointValidator(),
                clock,
                new ArrayList<>());
    }
}
