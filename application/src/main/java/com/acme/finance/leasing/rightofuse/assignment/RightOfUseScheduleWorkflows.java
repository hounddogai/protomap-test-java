package com.acme.finance.leasing.rightofuse.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RightOfUseScheduleWorkflows {
    private RightOfUseScheduleWorkflows() {}

    public static RightOfUseScheduleCoordinator newRightOfUseScheduleCoordinator(RightOfUseScheduleStore store, Clock clock) {
        return new RightOfUseScheduleCoordinator(
                store,
                RightOfUseScheduleRules.defaultRightOfUseScheduleValidator(),
                clock,
                new ArrayList<>());
    }
}
