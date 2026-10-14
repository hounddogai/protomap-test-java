package com.acme.finance.credit.limitbreach.snapshot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LimitBreachSnapshotWorkflows {
    private LimitBreachSnapshotWorkflows() {}

    public static LimitBreachSnapshotDesk newLimitBreachSnapshotDesk(LimitBreachSnapshotStore store, Clock clock, Registry flags) {
        return new LimitBreachSnapshotDesk(
                store,
                LimitBreachSnapshotRules.defaultLimitBreachSnapshotValidator(),
                clock,
                new ArrayList<>(),
                LimitBreachSnapshotEngines.defaultLimitBreachSnapshotEngine(flags));
    }
}
