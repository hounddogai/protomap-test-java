package com.acme.finance.taxops.withholding.withholdingrule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WithholdingSnapshotWorkflows {
    private WithholdingSnapshotWorkflows() {}

    public static WithholdingSnapshotService newWithholdingSnapshotService(WithholdingSnapshotStore store, Clock clock) {
        return new WithholdingSnapshotService(
                store,
                WithholdingSnapshotRules.defaultWithholdingSnapshotValidator(),
                clock,
                new ArrayList<>());
    }
}
