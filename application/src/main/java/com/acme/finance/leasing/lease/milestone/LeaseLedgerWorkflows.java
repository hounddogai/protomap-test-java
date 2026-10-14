package com.acme.finance.leasing.lease.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LeaseLedgerWorkflows {
    private LeaseLedgerWorkflows() {}

    public static LeaseLedgerWorkflow newLeaseLedgerWorkflow(LeaseLedgerStore store, Clock clock) {
        return new LeaseLedgerWorkflow(
                store,
                LeaseLedgerRules.defaultLeaseLedgerValidator(),
                clock,
                new ArrayList<>(),
                LeaseLedgerEngines.defaultLeaseLedgerEngine());
    }
}
