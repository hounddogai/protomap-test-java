package com.acme.finance.revrec.schedule.schedulebatch;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CappedScheduleQuotaWorkflows {
    private CappedScheduleQuotaWorkflows() {}

    public static CappedScheduleQuotaDesk newCappedScheduleQuotaDesk(CappedScheduleQuotaStore store, Clock clock, Registry flags) {
        return new CappedScheduleQuotaDesk(
                store,
                CappedScheduleQuotaRules.defaultCappedScheduleQuotaValidator(),
                clock,
                new ArrayList<>(),
                CappedScheduleQuotaEngines.defaultCappedScheduleQuotaEngine(flags));
    }
}
