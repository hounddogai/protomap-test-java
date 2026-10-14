package com.acme.finance.cashmgmt.pool.ledger;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyPoolSegmentWorkflows {
    private LegacyPoolSegmentWorkflows() {}

    public static LegacyPoolSegmentWorkflow newLegacyPoolSegmentWorkflow(LegacyPoolSegmentStore store, Clock clock) {
        return new LegacyPoolSegmentWorkflow(
                store,
                LegacyPoolSegmentRules.defaultLegacyPoolSegmentValidator(),
                clock,
                new ArrayList<>());
    }
}
