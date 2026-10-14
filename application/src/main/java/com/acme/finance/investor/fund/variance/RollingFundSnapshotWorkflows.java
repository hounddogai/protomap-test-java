package com.acme.finance.investor.fund.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RollingFundSnapshotWorkflows {
    private RollingFundSnapshotWorkflows() {}

    public static RollingFundSnapshotService newRollingFundSnapshotService(RollingFundSnapshotStore store, Clock clock) {
        return new RollingFundSnapshotService(
                store,
                RollingFundSnapshotRules.defaultRollingFundSnapshotValidator(),
                clock,
                new ArrayList<>());
    }
}
