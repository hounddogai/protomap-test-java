package com.acme.finance.fpna.driver.driveroverride;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DriverScheduleWorkflows {
    private DriverScheduleWorkflows() {}

    public static DriverScheduleDesk newDriverScheduleDesk(DriverScheduleStore store, Clock clock, Registry flags) {
        return new DriverScheduleDesk(
                store,
                DriverScheduleRules.defaultDriverScheduleValidator(),
                clock,
                new ArrayList<>(),
                DriverScheduleEngines.defaultDriverScheduleEngine(flags));
    }
}
