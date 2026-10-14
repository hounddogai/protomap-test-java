package com.acme.finance.investor.distribution.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DistributionBatchWorkflows {
    private DistributionBatchWorkflows() {}

    public static DistributionBatchService newDistributionBatchService(DistributionBatchStore store, Clock clock) {
        return new DistributionBatchService(
                store,
                DistributionBatchRules.defaultDistributionBatchValidator(),
                clock,
                new ArrayList<>(),
                DistributionBatchEngines.defaultDistributionBatchEngine());
    }
}
