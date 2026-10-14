package com.acme.finance.cashmgmt.cashposition.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CashPositionSnapshotWorkflows {
    private CashPositionSnapshotWorkflows() {}

    public static CashPositionSnapshotCoordinator newCashPositionSnapshotCoordinator(CashPositionSnapshotStore store, Clock clock) {
        return new CashPositionSnapshotCoordinator(
                store,
                CashPositionSnapshotRules.defaultCashPositionSnapshotValidator(),
                clock,
                new ArrayList<>(),
                CashPositionSnapshotEngines.defaultCashPositionSnapshotEngine());
    }
}
