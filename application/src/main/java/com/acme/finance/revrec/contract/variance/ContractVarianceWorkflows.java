package com.acme.finance.revrec.contract.variance;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ContractVarianceWorkflows {
    private ContractVarianceWorkflows() {}

    public static ContractVarianceWorkflow newContractVarianceWorkflow(ContractVarianceStore store, Clock clock, Registry flags) {
        return new ContractVarianceWorkflow(
                store,
                ContractVarianceRules.defaultContractVarianceValidator(),
                clock,
                new ArrayList<>(),
                ContractVarianceEngines.defaultContractVarianceEngine(flags));
    }
}
