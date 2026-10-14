package com.acme.finance.revrec.schedule.allocation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduleQuotaWorkflows {
    private ScheduleQuotaWorkflows() {}

    public static ScheduleQuotaWorkflow newScheduleQuotaWorkflow(ScheduleQuotaStore store, Clock clock, Registry flags) {
        return new ScheduleQuotaWorkflow(
                store,
                ScheduleQuotaRules.defaultScheduleQuotaValidator(),
                clock,
                new ArrayList<>(),
                ScheduleQuotaEngines.defaultScheduleQuotaEngine(flags));
    }
}
