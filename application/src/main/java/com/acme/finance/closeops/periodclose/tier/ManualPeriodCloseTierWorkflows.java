package com.acme.finance.closeops.periodclose.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualPeriodCloseTierWorkflows {
    private ManualPeriodCloseTierWorkflows() {}

    public static ManualPeriodCloseTierCoordinator newManualPeriodCloseTierCoordinator(ManualPeriodCloseTierStore store, Clock clock) {
        return new ManualPeriodCloseTierCoordinator(
                store,
                ManualPeriodCloseTierRules.defaultManualPeriodCloseTierValidator(),
                clock,
                new ArrayList<>(),
                ManualPeriodCloseTierEngines.defaultManualPeriodCloseTierEngine());
    }
}
