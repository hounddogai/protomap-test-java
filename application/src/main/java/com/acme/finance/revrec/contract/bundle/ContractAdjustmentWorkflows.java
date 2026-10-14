package com.acme.finance.revrec.contract.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ContractAdjustmentWorkflows {
    private ContractAdjustmentWorkflows() {}

    public static ContractAdjustmentManager newContractAdjustmentManager(ContractAdjustmentStore store, Clock clock) {
        return new ContractAdjustmentManager(
                store,
                ContractAdjustmentRules.defaultContractAdjustmentValidator(),
                clock,
                new ArrayList<>());
    }
}
