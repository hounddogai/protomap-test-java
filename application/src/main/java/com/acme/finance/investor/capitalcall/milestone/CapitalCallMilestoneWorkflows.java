package com.acme.finance.investor.capitalcall.milestone;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CapitalCallMilestoneWorkflows {
    private CapitalCallMilestoneWorkflows() {}

    public static CapitalCallMilestoneDesk newCapitalCallMilestoneDesk(CapitalCallMilestoneStore store, Clock clock, Registry flags) {
        return new CapitalCallMilestoneDesk(
                store,
                CapitalCallMilestoneRules.defaultCapitalCallMilestoneValidator(),
                clock,
                new ArrayList<>(),
                CapitalCallMilestoneEngines.defaultCapitalCallMilestoneEngine(flags));
    }
}
