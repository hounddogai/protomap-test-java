package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RemeasurementPlanWorkflows {
    private RemeasurementPlanWorkflows() {}

    public static RemeasurementPlanManager newRemeasurementPlanManager(RemeasurementPlanStore store, Clock clock, Registry flags) {
        return new RemeasurementPlanManager(
                store,
                RemeasurementPlanRules.defaultRemeasurementPlanValidator(),
                clock,
                new ArrayList<>(),
                RemeasurementPlanEngines.defaultRemeasurementPlanEngine(flags));
    }
}
