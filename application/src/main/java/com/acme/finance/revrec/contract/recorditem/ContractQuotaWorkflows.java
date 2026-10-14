package com.acme.finance.revrec.contract.recorditem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ContractQuotaWorkflows {
    private ContractQuotaWorkflows() {}

    public static ContractQuotaDesk newContractQuotaDesk(ContractQuotaStore store, Clock clock, Registry flags) {
        return new ContractQuotaDesk(
                store,
                ContractQuotaRules.defaultContractQuotaValidator(),
                clock,
                new ArrayList<>(),
                ContractQuotaEngines.defaultContractQuotaEngine(flags));
    }
}
