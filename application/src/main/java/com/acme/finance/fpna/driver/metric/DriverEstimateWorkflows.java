package com.acme.finance.fpna.driver.metric;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DriverEstimateWorkflows {
    private DriverEstimateWorkflows() {}

    public static DriverEstimateService newDriverEstimateService(DriverEstimateStore store, Clock clock, Registry flags) {
        return new DriverEstimateService(
                store,
                DriverEstimateRules.defaultDriverEstimateValidator(),
                clock,
                new ArrayList<>(),
                DriverEstimateEngines.defaultDriverEstimateEngine(flags));
    }
}
