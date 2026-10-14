package com.acme.finance.closeops.periodclose.rule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PeriodCloseAssignmentWorkflows {
    private PeriodCloseAssignmentWorkflows() {}

    public static PeriodCloseAssignmentDesk newPeriodCloseAssignmentDesk(PeriodCloseAssignmentStore store, Clock clock, Registry flags) {
        return new PeriodCloseAssignmentDesk(
                store,
                PeriodCloseAssignmentRules.defaultPeriodCloseAssignmentValidator(),
                clock,
                new ArrayList<>(),
                PeriodCloseAssignmentEngines.defaultPeriodCloseAssignmentEngine(flags));
    }
}
