package com.acme.finance.regreport.statutoryreturn.assignment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class StatutoryReturnAssignmentWorkflows {
    private StatutoryReturnAssignmentWorkflows() {}

    public static StatutoryReturnAssignmentService newStatutoryReturnAssignmentService(StatutoryReturnAssignmentStore store, Clock clock, Registry flags) {
        return new StatutoryReturnAssignmentService(
                store,
                StatutoryReturnAssignmentRules.defaultStatutoryReturnAssignmentValidator(),
                clock,
                new ArrayList<>(),
                StatutoryReturnAssignmentEngines.defaultStatutoryReturnAssignmentEngine(flags));
    }
}
