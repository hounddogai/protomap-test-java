package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SweepBaselineWorkflows {
    private SweepBaselineWorkflows() {}

    public static SweepBaselineCoordinator newSweepBaselineCoordinator(SweepBaselineStore store, Clock clock) {
        return new SweepBaselineCoordinator(
                store,
                SweepBaselineRules.defaultSweepBaselineValidator(),
                clock,
                new ArrayList<>());
    }
}
