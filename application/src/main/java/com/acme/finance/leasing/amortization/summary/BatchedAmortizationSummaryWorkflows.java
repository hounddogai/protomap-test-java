package com.acme.finance.leasing.amortization.summary;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BatchedAmortizationSummaryWorkflows {
    private BatchedAmortizationSummaryWorkflows() {}

    public static BatchedAmortizationSummaryWorkflow newBatchedAmortizationSummaryWorkflow(BatchedAmortizationSummaryStore store, Clock clock, Registry flags) {
        return new BatchedAmortizationSummaryWorkflow(
                store,
                BatchedAmortizationSummaryRules.defaultBatchedAmortizationSummaryValidator(),
                clock,
                new ArrayList<>(),
                BatchedAmortizationSummaryEngines.defaultBatchedAmortizationSummaryEngine(flags));
    }
}
