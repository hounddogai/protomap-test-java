package com.acme.finance.fpna.driver.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DriverMappingWorkflows {
    private DriverMappingWorkflows() {}

    public static DriverMappingDesk newDriverMappingDesk(DriverMappingStore store, Clock clock) {
        return new DriverMappingDesk(
                store,
                DriverMappingRules.defaultDriverMappingValidator(),
                clock,
                new ArrayList<>(),
                DriverMappingEngines.defaultDriverMappingEngine());
    }
}
