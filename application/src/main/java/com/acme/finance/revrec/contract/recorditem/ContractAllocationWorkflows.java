package com.acme.finance.revrec.contract.recorditem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ContractAllocationWorkflows {
    private ContractAllocationWorkflows() {}

    public static ContractAllocationWorkflow newContractAllocationWorkflow(ContractAllocationStore store, Clock clock, Registry flags) {
        return new ContractAllocationWorkflow(
                store,
                ContractAllocationRules.defaultContractAllocationValidator(),
                clock,
                new ArrayList<>(),
                ContractAllocationEngines.defaultContractAllocationEngine(flags));
    }
}
