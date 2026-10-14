package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PolicyBreachDraftWorkflows {
    private PolicyBreachDraftWorkflows() {}

    public static PolicyBreachDraftDesk newPolicyBreachDraftDesk(PolicyBreachDraftStore store, Clock clock, Registry flags) {
        return new PolicyBreachDraftDesk(
                store,
                PolicyBreachDraftRules.defaultPolicyBreachDraftValidator(),
                clock,
                new ArrayList<>(),
                PolicyBreachDraftEngines.defaultPolicyBreachDraftEngine(flags));
    }
}
