package com.acme.finance.revrec.schedule.claim;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduleClaimWorkflows {
    private ScheduleClaimWorkflows() {}

    public static ScheduleClaimWorkflow newScheduleClaimWorkflow(ScheduleClaimStore store, Clock clock, Registry flags) {
        return new ScheduleClaimWorkflow(
                store,
                ScheduleClaimRules.defaultScheduleClaimValidator(),
                clock,
                new ArrayList<>(),
                ScheduleClaimEngines.defaultScheduleClaimEngine(flags));
    }
}
