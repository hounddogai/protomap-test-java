package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BatchedHeadcountPlanManifestWorkflows {
    private BatchedHeadcountPlanManifestWorkflows() {}

    public static BatchedHeadcountPlanManifestCoordinator newBatchedHeadcountPlanManifestCoordinator(BatchedHeadcountPlanManifestStore store, Clock clock) {
        return new BatchedHeadcountPlanManifestCoordinator(
                store,
                BatchedHeadcountPlanManifestRules.defaultBatchedHeadcountPlanManifestValidator(),
                clock,
                new ArrayList<>(),
                BatchedHeadcountPlanManifestEngines.defaultBatchedHeadcountPlanManifestEngine());
    }
}
