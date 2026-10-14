package com.acme.finance.leasing.remeasurement.score;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RemeasurementScoreWorkflows {
    private RemeasurementScoreWorkflows() {}

    public static RemeasurementScoreService newRemeasurementScoreService(RemeasurementScoreStore store, Clock clock) {
        return new RemeasurementScoreService(
                store,
                RemeasurementScoreRules.defaultRemeasurementScoreValidator(),
                clock,
                new ArrayList<>());
    }
}
