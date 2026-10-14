package com.acme.finance.spendctl.spendlimit.bundle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SpendLimitSnapshotWorkflows {
    private SpendLimitSnapshotWorkflows() {}

    public static SpendLimitSnapshotCoordinator newSpendLimitSnapshotCoordinator(SpendLimitSnapshotStore store, Clock clock, Registry flags) {
        return new SpendLimitSnapshotCoordinator(
                store,
                SpendLimitSnapshotRules.defaultSpendLimitSnapshotValidator(),
                clock,
                new ArrayList<>(),
                SpendLimitSnapshotEngines.defaultSpendLimitSnapshotEngine(flags));
    }
}
