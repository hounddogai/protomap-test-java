package com.acme.finance.revrec.contract.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ContractSegmentWorkflows {
    private ContractSegmentWorkflows() {}

    public static ContractSegmentCoordinator newContractSegmentCoordinator(ContractSegmentStore store, Clock clock) {
        return new ContractSegmentCoordinator(
                store,
                ContractSegmentRules.defaultContractSegmentValidator(),
                clock,
                new ArrayList<>(),
                ContractSegmentEngines.defaultContractSegmentEngine());
    }
}
