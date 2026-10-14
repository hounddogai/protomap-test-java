package com.acme.finance.cashmgmt.cashposition.checkpoint;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduledCashPositionCheckpointWorkflows {
    private ScheduledCashPositionCheckpointWorkflows() {}

    public static ScheduledCashPositionCheckpointCoordinator newScheduledCashPositionCheckpointCoordinator(ScheduledCashPositionCheckpointStore store, Clock clock, Registry flags) {
        return new ScheduledCashPositionCheckpointCoordinator(
                store,
                ScheduledCashPositionCheckpointRules.defaultScheduledCashPositionCheckpointValidator(),
                clock,
                new ArrayList<>(),
                ScheduledCashPositionCheckpointEngines.defaultScheduledCashPositionCheckpointEngine(flags));
    }
}
