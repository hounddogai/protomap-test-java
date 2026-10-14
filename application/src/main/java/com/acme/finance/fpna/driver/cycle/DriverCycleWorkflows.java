package com.acme.finance.fpna.driver.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DriverCycleWorkflows {
    private DriverCycleWorkflows() {}

    public static DriverCycleCoordinator newDriverCycleCoordinator(DriverCycleStore store, Clock clock) {
        return new DriverCycleCoordinator(
                store,
                DriverCycleRules.defaultDriverCycleValidator(),
                clock,
                new ArrayList<>(),
                DriverCycleEngines.defaultDriverCycleEngine());
    }
}
