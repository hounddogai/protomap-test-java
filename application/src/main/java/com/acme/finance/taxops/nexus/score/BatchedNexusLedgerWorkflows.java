package com.acme.finance.taxops.nexus.score;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BatchedNexusLedgerWorkflows {
    private BatchedNexusLedgerWorkflows() {}

    public static BatchedNexusLedgerWorkflow newBatchedNexusLedgerWorkflow(BatchedNexusLedgerStore store, Clock clock) {
        return new BatchedNexusLedgerWorkflow(
                store,
                BatchedNexusLedgerRules.defaultBatchedNexusLedgerValidator(),
                clock,
                new ArrayList<>());
    }
}
