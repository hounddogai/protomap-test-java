package com.acme.finance.fpna.scenario.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RollingScenarioBundleWorkflows {
    private RollingScenarioBundleWorkflows() {}

    public static RollingScenarioBundleManager newRollingScenarioBundleManager(RollingScenarioBundleStore store, Clock clock) {
        return new RollingScenarioBundleManager(
                store,
                RollingScenarioBundleRules.defaultRollingScenarioBundleValidator(),
                clock,
                new ArrayList<>(),
                RollingScenarioBundleEngines.defaultRollingScenarioBundleEngine());
    }
}
