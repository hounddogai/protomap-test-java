package com.acme.finance.closeops.elimination.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class EliminationAssignmentWorkflows {
    private EliminationAssignmentWorkflows() {}

    public static EliminationAssignmentService newEliminationAssignmentService(EliminationAssignmentStore store, Clock clock) {
        return new EliminationAssignmentService(
                store,
                EliminationAssignmentRules.defaultEliminationAssignmentValidator(),
                clock,
                new ArrayList<>(),
                EliminationAssignmentEngines.defaultEliminationAssignmentEngine());
    }
}
