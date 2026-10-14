package com.acme.finance.leasing.remeasurement.rule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RemeasurementDigestWorkflows {
    private RemeasurementDigestWorkflows() {}

    public static RemeasurementDigestCoordinator newRemeasurementDigestCoordinator(RemeasurementDigestStore store, Clock clock, Registry flags) {
        return new RemeasurementDigestCoordinator(
                store,
                RemeasurementDigestRules.defaultRemeasurementDigestValidator(),
                clock,
                new ArrayList<>(),
                RemeasurementDigestEngines.defaultRemeasurementDigestEngine(flags));
    }
}
