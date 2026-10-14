package com.acme.finance.leasing.paymentschedule.proposal;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BatchedPaymentScheduleBatchWorkflows {
    private BatchedPaymentScheduleBatchWorkflows() {}

    public static BatchedPaymentScheduleBatchWorkflow newBatchedPaymentScheduleBatchWorkflow(BatchedPaymentScheduleBatchStore store, Clock clock, Registry flags) {
        return new BatchedPaymentScheduleBatchWorkflow(
                store,
                BatchedPaymentScheduleBatchRules.defaultBatchedPaymentScheduleBatchValidator(),
                clock,
                new ArrayList<>(),
                BatchedPaymentScheduleBatchEngines.defaultBatchedPaymentScheduleBatchEngine(flags));
    }
}
