package com.acme.finance.fpna.driver.summary;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PrimaryDriverScheduleWorkflows {
    private PrimaryDriverScheduleWorkflows() {}

    public static PrimaryDriverScheduleCoordinator newPrimaryDriverScheduleCoordinator(PrimaryDriverScheduleStore store, Clock clock, Registry flags) {
        return new PrimaryDriverScheduleCoordinator(
                store,
                PrimaryDriverScheduleRules.defaultPrimaryDriverScheduleValidator(),
                clock,
                new ArrayList<>(),
                PrimaryDriverScheduleEngines.defaultPrimaryDriverScheduleEngine(flags));
    }
}
