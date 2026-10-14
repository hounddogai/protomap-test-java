package com.acme.finance.fpna.driver.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DriverManifestWorkflows {
    private DriverManifestWorkflows() {}

    public static DriverManifestCoordinator newDriverManifestCoordinator(DriverManifestStore store, Clock clock) {
        return new DriverManifestCoordinator(
                store,
                DriverManifestRules.defaultDriverManifestValidator(),
                clock,
                new ArrayList<>());
    }
}
