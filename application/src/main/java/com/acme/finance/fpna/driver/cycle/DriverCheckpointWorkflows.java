package com.acme.finance.fpna.driver.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DriverCheckpointWorkflows {
    private DriverCheckpointWorkflows() {}

    public static DriverCheckpointWorkflow newDriverCheckpointWorkflow(DriverCheckpointStore store, Clock clock) {
        return new DriverCheckpointWorkflow(
                store,
                DriverCheckpointRules.defaultDriverCheckpointValidator(),
                clock,
                new ArrayList<>());
    }
}
