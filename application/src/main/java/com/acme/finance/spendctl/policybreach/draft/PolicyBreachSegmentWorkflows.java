package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PolicyBreachSegmentWorkflows {
    private PolicyBreachSegmentWorkflows() {}

    public static PolicyBreachSegmentService newPolicyBreachSegmentService(PolicyBreachSegmentStore store, Clock clock) {
        return new PolicyBreachSegmentService(
                store,
                PolicyBreachSegmentRules.defaultPolicyBreachSegmentValidator(),
                clock,
                new ArrayList<>(),
                PolicyBreachSegmentEngines.defaultPolicyBreachSegmentEngine());
    }
}
