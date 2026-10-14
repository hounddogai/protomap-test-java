package com.acme.finance.credit.covenant.template;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CovenantAssignmentWorkflows {
    private CovenantAssignmentWorkflows() {}

    public static CovenantAssignmentWorkflow newCovenantAssignmentWorkflow(CovenantAssignmentStore store, Clock clock) {
        return new CovenantAssignmentWorkflow(
                store,
                CovenantAssignmentRules.defaultCovenantAssignmentValidator(),
                clock,
                new ArrayList<>(),
                CovenantAssignmentEngines.defaultCovenantAssignmentEngine());
    }
}
