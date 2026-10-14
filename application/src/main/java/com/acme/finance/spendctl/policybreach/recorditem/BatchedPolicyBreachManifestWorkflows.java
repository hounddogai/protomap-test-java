package com.acme.finance.spendctl.policybreach.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BatchedPolicyBreachManifestWorkflows {
    private BatchedPolicyBreachManifestWorkflows() {}

    public static BatchedPolicyBreachManifestService newBatchedPolicyBreachManifestService(BatchedPolicyBreachManifestStore store, Clock clock) {
        return new BatchedPolicyBreachManifestService(
                store,
                BatchedPolicyBreachManifestRules.defaultBatchedPolicyBreachManifestValidator(),
                clock,
                new ArrayList<>());
    }
}
