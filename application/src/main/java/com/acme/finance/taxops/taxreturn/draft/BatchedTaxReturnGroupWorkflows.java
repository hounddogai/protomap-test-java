package com.acme.finance.taxops.taxreturn.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BatchedTaxReturnGroupWorkflows {
    private BatchedTaxReturnGroupWorkflows() {}

    public static BatchedTaxReturnGroupWorkflow newBatchedTaxReturnGroupWorkflow(BatchedTaxReturnGroupStore store, Clock clock) {
        return new BatchedTaxReturnGroupWorkflow(
                store,
                BatchedTaxReturnGroupRules.defaultBatchedTaxReturnGroupValidator(),
                clock,
                new ArrayList<>(),
                BatchedTaxReturnGroupEngines.defaultBatchedTaxReturnGroupEngine());
    }
}
