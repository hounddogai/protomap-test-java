package com.acme.finance.spendctl.policybreach.review;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StrictPolicyBreachClaimWorkflows {
    private StrictPolicyBreachClaimWorkflows() {}

    public static StrictPolicyBreachClaimWorkflow newStrictPolicyBreachClaimWorkflow(StrictPolicyBreachClaimStore store, Clock clock) {
        return new StrictPolicyBreachClaimWorkflow(
                store,
                StrictPolicyBreachClaimRules.defaultStrictPolicyBreachClaimValidator(),
                clock,
                new ArrayList<>());
    }
}
