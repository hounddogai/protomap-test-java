package com.acme.finance.investor.fund.fundsnapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StrictFundSnapshotWorkflows {
    private StrictFundSnapshotWorkflows() {}

    public static StrictFundSnapshotWorkflow newStrictFundSnapshotWorkflow(StrictFundSnapshotStore store, Clock clock) {
        return new StrictFundSnapshotWorkflow(
                store,
                StrictFundSnapshotRules.defaultStrictFundSnapshotValidator(),
                clock,
                new ArrayList<>());
    }
}
