package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PeriodCloseGroupWorkflows {
    private PeriodCloseGroupWorkflows() {}

    public static PeriodCloseGroupWorkflow newPeriodCloseGroupWorkflow(PeriodCloseGroupStore store, Clock clock, Registry flags) {
        return new PeriodCloseGroupWorkflow(
                store,
                PeriodCloseGroupRules.defaultPeriodCloseGroupValidator(),
                clock,
                new ArrayList<>(),
                PeriodCloseGroupEngines.defaultPeriodCloseGroupEngine(flags));
    }
}
