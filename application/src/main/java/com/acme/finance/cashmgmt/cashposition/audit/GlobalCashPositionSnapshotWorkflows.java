package com.acme.finance.cashmgmt.cashposition.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalCashPositionSnapshotWorkflows {
    private GlobalCashPositionSnapshotWorkflows() {}

    public static GlobalCashPositionSnapshotDesk newGlobalCashPositionSnapshotDesk(GlobalCashPositionSnapshotStore store, Clock clock) {
        return new GlobalCashPositionSnapshotDesk(
                store,
                GlobalCashPositionSnapshotRules.defaultGlobalCashPositionSnapshotValidator(),
                clock,
                new ArrayList<>());
    }
}
