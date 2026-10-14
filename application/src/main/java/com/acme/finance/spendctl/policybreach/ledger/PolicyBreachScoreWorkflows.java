package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PolicyBreachScoreWorkflows {
    private PolicyBreachScoreWorkflows() {}

    public static PolicyBreachScoreWorkflow newPolicyBreachScoreWorkflow(PolicyBreachScoreStore store, Clock clock) {
        return new PolicyBreachScoreWorkflow(
                store,
                PolicyBreachScoreRules.defaultPolicyBreachScoreValidator(),
                clock,
                new ArrayList<>(),
                PolicyBreachScoreEngines.defaultPolicyBreachScoreEngine());
    }
}
