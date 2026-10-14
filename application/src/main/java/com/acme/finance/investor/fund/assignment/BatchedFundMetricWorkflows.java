package com.acme.finance.investor.fund.assignment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BatchedFundMetricWorkflows {
    private BatchedFundMetricWorkflows() {}

    public static BatchedFundMetricCoordinator newBatchedFundMetricCoordinator(BatchedFundMetricStore store, Clock clock, Registry flags) {
        return new BatchedFundMetricCoordinator(
                store,
                BatchedFundMetricRules.defaultBatchedFundMetricValidator(),
                clock,
                new ArrayList<>(),
                BatchedFundMetricEngines.defaultBatchedFundMetricEngine(flags));
    }
}
