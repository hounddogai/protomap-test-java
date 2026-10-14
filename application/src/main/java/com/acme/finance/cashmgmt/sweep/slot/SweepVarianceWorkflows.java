package com.acme.finance.cashmgmt.sweep.slot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SweepVarianceWorkflows {
    private SweepVarianceWorkflows() {}

    public static SweepVarianceWorkflow newSweepVarianceWorkflow(SweepVarianceStore store, Clock clock, Registry flags) {
        return new SweepVarianceWorkflow(
                store,
                SweepVarianceRules.defaultSweepVarianceValidator(),
                clock,
                new ArrayList<>(),
                SweepVarianceEngines.defaultSweepVarianceEngine(flags));
    }
}
