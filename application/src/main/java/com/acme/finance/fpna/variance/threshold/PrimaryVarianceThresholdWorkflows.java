package com.acme.finance.fpna.variance.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PrimaryVarianceThresholdWorkflows {
    private PrimaryVarianceThresholdWorkflows() {}

    public static PrimaryVarianceThresholdCoordinator newPrimaryVarianceThresholdCoordinator(PrimaryVarianceThresholdStore store, Clock clock) {
        return new PrimaryVarianceThresholdCoordinator(
                store,
                PrimaryVarianceThresholdRules.defaultPrimaryVarianceThresholdValidator(),
                clock,
                new ArrayList<>(),
                PrimaryVarianceThresholdEngines.defaultPrimaryVarianceThresholdEngine());
    }
}
