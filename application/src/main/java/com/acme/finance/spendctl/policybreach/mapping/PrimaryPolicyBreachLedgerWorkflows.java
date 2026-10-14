package com.acme.finance.spendctl.policybreach.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PrimaryPolicyBreachLedgerWorkflows {
    private PrimaryPolicyBreachLedgerWorkflows() {}

    public static PrimaryPolicyBreachLedgerWorkflow newPrimaryPolicyBreachLedgerWorkflow(PrimaryPolicyBreachLedgerStore store, Clock clock) {
        return new PrimaryPolicyBreachLedgerWorkflow(
                store,
                PrimaryPolicyBreachLedgerRules.defaultPrimaryPolicyBreachLedgerValidator(),
                clock,
                new ArrayList<>());
    }
}
