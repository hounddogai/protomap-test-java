package com.acme.finance.leasing.remeasurement.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RemeasurementCycleWorkflows {
    private RemeasurementCycleWorkflows() {}

    public static RemeasurementCycleDesk newRemeasurementCycleDesk(RemeasurementCycleStore store, Clock clock) {
        return new RemeasurementCycleDesk(
                store,
                RemeasurementCycleRules.defaultRemeasurementCycleValidator(),
                clock,
                new ArrayList<>(),
                RemeasurementCycleEngines.defaultRemeasurementCycleEngine());
    }
}
