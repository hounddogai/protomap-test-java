package com.acme.finance.revrec.contract.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ContractTierWorkflows {
    private ContractTierWorkflows() {}

    public static ContractTierService newContractTierService(ContractTierStore store, Clock clock) {
        return new ContractTierService(
                store,
                ContractTierRules.defaultContractTierValidator(),
                clock,
                new ArrayList<>());
    }
}
