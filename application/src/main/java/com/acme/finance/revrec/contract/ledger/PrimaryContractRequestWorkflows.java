package com.acme.finance.revrec.contract.ledger;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PrimaryContractRequestWorkflows {
    private PrimaryContractRequestWorkflows() {}

    public static PrimaryContractRequestWorkflow newPrimaryContractRequestWorkflow(PrimaryContractRequestStore store, Clock clock, Registry flags) {
        return new PrimaryContractRequestWorkflow(
                store,
                PrimaryContractRequestRules.defaultPrimaryContractRequestValidator(),
                clock,
                new ArrayList<>(),
                PrimaryContractRequestEngines.defaultPrimaryContractRequestEngine(flags));
    }
}
