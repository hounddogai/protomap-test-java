package com.acme.finance.revrec.schedule.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduleBatchWorkflows {
    private ScheduleBatchWorkflows() {}

    public static ScheduleBatchCoordinator newScheduleBatchCoordinator(ScheduleBatchStore store, Clock clock) {
        return new ScheduleBatchCoordinator(
                store,
                ScheduleBatchRules.defaultScheduleBatchValidator(),
                clock,
                new ArrayList<>());
    }
}
