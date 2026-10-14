package com.acme.finance.revrec.billing.window;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BatchedBillingCheckpointWorkflows {
    private BatchedBillingCheckpointWorkflows() {}

    public static BatchedBillingCheckpointWorkflow newBatchedBillingCheckpointWorkflow(BatchedBillingCheckpointStore store, Clock clock, Registry flags) {
        return new BatchedBillingCheckpointWorkflow(
                store,
                BatchedBillingCheckpointRules.defaultBatchedBillingCheckpointValidator(),
                clock,
                new ArrayList<>(),
                BatchedBillingCheckpointEngines.defaultBatchedBillingCheckpointEngine(flags));
    }
}
