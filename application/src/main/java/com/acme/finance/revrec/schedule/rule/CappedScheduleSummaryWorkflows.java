package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CappedScheduleSummaryWorkflows {
    private CappedScheduleSummaryWorkflows() {}

    public static CappedScheduleSummaryDesk newCappedScheduleSummaryDesk(CappedScheduleSummaryStore store, Clock clock, Registry flags) {
        return new CappedScheduleSummaryDesk(
                store,
                CappedScheduleSummaryRules.defaultCappedScheduleSummaryValidator(),
                clock,
                new ArrayList<>(),
                CappedScheduleSummaryEngines.defaultCappedScheduleSummaryEngine(flags));
    }
}
