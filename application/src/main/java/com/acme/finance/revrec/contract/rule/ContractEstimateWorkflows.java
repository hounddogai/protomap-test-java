package com.acme.finance.revrec.contract.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ContractEstimateWorkflows {
    private ContractEstimateWorkflows() {}

    public static ContractEstimateWorkflow newContractEstimateWorkflow(ContractEstimateStore store, Clock clock) {
        return new ContractEstimateWorkflow(
                store,
                ContractEstimateRules.defaultContractEstimateValidator(),
                clock,
                new ArrayList<>());
    }
}
