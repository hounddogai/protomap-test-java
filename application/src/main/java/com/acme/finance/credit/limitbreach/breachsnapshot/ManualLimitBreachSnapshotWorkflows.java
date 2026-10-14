package com.acme.finance.credit.limitbreach.breachsnapshot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ManualLimitBreachSnapshotWorkflows {
    private ManualLimitBreachSnapshotWorkflows() {}

    public static ManualLimitBreachSnapshotService newManualLimitBreachSnapshotService(ManualLimitBreachSnapshotStore store, Clock clock, Registry flags) {
        return new ManualLimitBreachSnapshotService(
                store,
                ManualLimitBreachSnapshotRules.defaultManualLimitBreachSnapshotValidator(),
                clock,
                new ArrayList<>(),
                ManualLimitBreachSnapshotEngines.defaultManualLimitBreachSnapshotEngine(flags));
    }
}
