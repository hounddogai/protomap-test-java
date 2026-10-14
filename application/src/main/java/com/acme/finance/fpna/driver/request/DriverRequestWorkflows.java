package com.acme.finance.fpna.driver.request;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DriverRequestWorkflows {
    private DriverRequestWorkflows() {}

    public static DriverRequestWorkflow newDriverRequestWorkflow(DriverRequestStore store, Clock clock, Registry flags) {
        return new DriverRequestWorkflow(
                store,
                DriverRequestRules.defaultDriverRequestValidator(),
                clock,
                new ArrayList<>(),
                DriverRequestEngines.defaultDriverRequestEngine(flags));
    }
}
