package com.acme.finance.cashmgmt.sweep.batch;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SweepBatchWorkflows {
    private SweepBatchWorkflows() {}

    public static SweepBatchDesk newSweepBatchDesk(SweepBatchStore store, Clock clock, Registry flags) {
        return new SweepBatchDesk(
                store,
                SweepBatchRules.defaultSweepBatchValidator(),
                clock,
                new ArrayList<>(),
                SweepBatchEngines.defaultSweepBatchEngine(flags));
    }
}
