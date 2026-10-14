package com.acme.finance.regreport.filing.snapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BatchedFilingAuditWorkflows {
    private BatchedFilingAuditWorkflows() {}

    public static BatchedFilingAuditService newBatchedFilingAuditService(BatchedFilingAuditStore store, Clock clock) {
        return new BatchedFilingAuditService(
                store,
                BatchedFilingAuditRules.defaultBatchedFilingAuditValidator(),
                clock,
                new ArrayList<>(),
                BatchedFilingAuditEngines.defaultBatchedFilingAuditEngine());
    }
}
