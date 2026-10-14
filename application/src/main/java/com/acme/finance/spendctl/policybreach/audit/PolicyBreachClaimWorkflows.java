package com.acme.finance.spendctl.policybreach.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PolicyBreachClaimWorkflows {
    private PolicyBreachClaimWorkflows() {}

    public static PolicyBreachClaimService newPolicyBreachClaimService(PolicyBreachClaimStore store, Clock clock) {
        return new PolicyBreachClaimService(
                store,
                PolicyBreachClaimRules.defaultPolicyBreachClaimValidator(),
                clock,
                new ArrayList<>());
    }
}
