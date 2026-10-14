package com.acme.finance.spendctl.policybreach.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PolicyBreachBatchWorkflows {
    private PolicyBreachBatchWorkflows() {}

    public static PolicyBreachBatchService newPolicyBreachBatchService(PolicyBreachBatchStore store, Clock clock) {
        return new PolicyBreachBatchService(
                store,
                PolicyBreachBatchRules.defaultPolicyBreachBatchValidator(),
                clock,
                new ArrayList<>(),
                PolicyBreachBatchEngines.defaultPolicyBreachBatchEngine());
    }
}
