package com.acme.finance.revrec.contract.allocation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ContractOverrideWorkflows {
    private ContractOverrideWorkflows() {}

    public static ContractOverrideWorkflow newContractOverrideWorkflow(ContractOverrideStore store, Clock clock, Registry flags) {
        return new ContractOverrideWorkflow(
                store,
                ContractOverrideRules.defaultContractOverrideValidator(),
                clock,
                new ArrayList<>(),
                ContractOverrideEngines.defaultContractOverrideEngine(flags));
    }
}
