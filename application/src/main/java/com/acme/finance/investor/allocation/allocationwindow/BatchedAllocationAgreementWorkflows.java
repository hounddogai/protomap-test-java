package com.acme.finance.investor.allocation.allocationwindow;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BatchedAllocationAgreementWorkflows {
    private BatchedAllocationAgreementWorkflows() {}

    public static BatchedAllocationAgreementDesk newBatchedAllocationAgreementDesk(BatchedAllocationAgreementStore store, Clock clock) {
        return new BatchedAllocationAgreementDesk(
                store,
                BatchedAllocationAgreementRules.defaultBatchedAllocationAgreementValidator(),
                clock,
                new ArrayList<>(),
                BatchedAllocationAgreementEngines.defaultBatchedAllocationAgreementEngine());
    }
}
