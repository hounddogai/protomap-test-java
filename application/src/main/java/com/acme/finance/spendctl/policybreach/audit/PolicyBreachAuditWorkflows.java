package com.acme.finance.spendctl.policybreach.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PolicyBreachAuditWorkflows {
    private PolicyBreachAuditWorkflows() {}

    public static PolicyBreachAuditWorkflow newPolicyBreachAuditWorkflow(PolicyBreachAuditStore store, Clock clock) {
        return new PolicyBreachAuditWorkflow(
                store,
                PolicyBreachAuditRules.defaultPolicyBreachAuditValidator(),
                clock,
                new ArrayList<>());
    }
}
