package com.acme.finance.revrec.schedule.metric;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BatchedScheduleLedgerWorkflows {
    private BatchedScheduleLedgerWorkflows() {}

    public static BatchedScheduleLedgerCoordinator newBatchedScheduleLedgerCoordinator(BatchedScheduleLedgerStore store, Clock clock, Registry flags) {
        return new BatchedScheduleLedgerCoordinator(
                store,
                BatchedScheduleLedgerRules.defaultBatchedScheduleLedgerValidator(),
                clock,
                new ArrayList<>(),
                BatchedScheduleLedgerEngines.defaultBatchedScheduleLedgerEngine(flags));
    }
}
