package com.acme.finance.revrec.contract.cycle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ContractCycleWorkflows {
    private ContractCycleWorkflows() {}

    public static ContractCycleManager newContractCycleManager(ContractCycleStore store, Clock clock, Registry flags) {
        return new ContractCycleManager(
                store,
                ContractCycleRules.defaultContractCycleValidator(),
                clock,
                new ArrayList<>(),
                ContractCycleEngines.defaultContractCycleEngine(flags));
    }
}
