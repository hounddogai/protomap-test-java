package com.acme.finance.credit.covenant.plan;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CovenantSnapshotWorkflows {
    private CovenantSnapshotWorkflows() {}

    public static CovenantSnapshotCoordinator newCovenantSnapshotCoordinator(CovenantSnapshotStore store, Clock clock, Registry flags) {
        return new CovenantSnapshotCoordinator(
                store,
                CovenantSnapshotRules.defaultCovenantSnapshotValidator(),
                clock,
                new ArrayList<>(),
                CovenantSnapshotEngines.defaultCovenantSnapshotEngine(flags));
    }
}
