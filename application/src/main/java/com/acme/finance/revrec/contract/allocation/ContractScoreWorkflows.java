package com.acme.finance.revrec.contract.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ContractScoreWorkflows {
    private ContractScoreWorkflows() {}

    public static ContractScoreManager newContractScoreManager(ContractScoreStore store, Clock clock) {
        return new ContractScoreManager(
                store,
                ContractScoreRules.defaultContractScoreValidator(),
                clock,
                new ArrayList<>());
    }
}
