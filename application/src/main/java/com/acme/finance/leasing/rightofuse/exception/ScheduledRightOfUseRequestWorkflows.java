package com.acme.finance.leasing.rightofuse.exception;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduledRightOfUseRequestWorkflows {
    private ScheduledRightOfUseRequestWorkflows() {}

    public static ScheduledRightOfUseRequestCoordinator newScheduledRightOfUseRequestCoordinator(ScheduledRightOfUseRequestStore store, Clock clock) {
        return new ScheduledRightOfUseRequestCoordinator(
                store,
                ScheduledRightOfUseRequestRules.defaultScheduledRightOfUseRequestValidator(),
                clock,
                new ArrayList<>());
    }
}
