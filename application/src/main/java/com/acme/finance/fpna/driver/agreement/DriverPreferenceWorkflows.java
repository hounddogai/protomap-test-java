package com.acme.finance.fpna.driver.agreement;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DriverPreferenceWorkflows {
    private DriverPreferenceWorkflows() {}

    public static DriverPreferenceCoordinator newDriverPreferenceCoordinator(DriverPreferenceStore store, Clock clock, Registry flags) {
        return new DriverPreferenceCoordinator(
                store,
                DriverPreferenceRules.defaultDriverPreferenceValidator(),
                clock,
                new ArrayList<>(),
                DriverPreferenceEngines.defaultDriverPreferenceEngine(flags));
    }
}
