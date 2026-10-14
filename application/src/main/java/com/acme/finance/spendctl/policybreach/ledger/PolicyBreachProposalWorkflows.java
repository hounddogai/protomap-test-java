package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PolicyBreachProposalWorkflows {
    private PolicyBreachProposalWorkflows() {}

    public static PolicyBreachProposalService newPolicyBreachProposalService(PolicyBreachProposalStore store, Clock clock, Registry flags) {
        return new PolicyBreachProposalService(
                store,
                PolicyBreachProposalRules.defaultPolicyBreachProposalValidator(),
                clock,
                new ArrayList<>(),
                PolicyBreachProposalEngines.defaultPolicyBreachProposalEngine(flags));
    }
}
