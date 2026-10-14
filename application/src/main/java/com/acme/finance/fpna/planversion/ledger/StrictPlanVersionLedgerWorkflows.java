package com.acme.finance.fpna.planversion.ledger;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StrictPlanVersionLedgerWorkflows {
    private StrictPlanVersionLedgerWorkflows() {}

    public static StrictPlanVersionLedgerManager newStrictPlanVersionLedgerManager(StrictPlanVersionLedgerStore store, Clock clock) {
        return new StrictPlanVersionLedgerManager(
                store,
                StrictPlanVersionLedgerRules.defaultStrictPlanVersionLedgerValidator(),
                clock,
                new ArrayList<>(),
                StrictPlanVersionLedgerEngines.defaultStrictPlanVersionLedgerEngine());
    }
}
