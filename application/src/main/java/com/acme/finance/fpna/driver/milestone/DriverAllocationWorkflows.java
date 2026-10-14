package com.acme.finance.fpna.driver.milestone;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DriverAllocationWorkflows {
    private DriverAllocationWorkflows() {}

    public static DriverAllocationWorkflow newDriverAllocationWorkflow(DriverAllocationStore store, Clock clock, Registry flags) {
        return new DriverAllocationWorkflow(
                store,
                DriverAllocationRules.defaultDriverAllocationValidator(),
                clock,
                new ArrayList<>(),
                DriverAllocationEngines.defaultDriverAllocationEngine(flags));
    }
}
