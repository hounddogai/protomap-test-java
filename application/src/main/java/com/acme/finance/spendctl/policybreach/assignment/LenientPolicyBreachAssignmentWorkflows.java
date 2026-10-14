package com.acme.finance.spendctl.policybreach.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LenientPolicyBreachAssignmentWorkflows {
    private LenientPolicyBreachAssignmentWorkflows() {}

    public static LenientPolicyBreachAssignmentDesk newLenientPolicyBreachAssignmentDesk(LenientPolicyBreachAssignmentStore store, Clock clock) {
        return new LenientPolicyBreachAssignmentDesk(
                store,
                LenientPolicyBreachAssignmentRules.defaultLenientPolicyBreachAssignmentValidator(),
                clock,
                new ArrayList<>(),
                LenientPolicyBreachAssignmentEngines.defaultLenientPolicyBreachAssignmentEngine());
    }
}
