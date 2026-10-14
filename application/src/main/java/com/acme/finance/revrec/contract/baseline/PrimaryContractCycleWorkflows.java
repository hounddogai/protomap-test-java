package com.acme.finance.revrec.contract.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PrimaryContractCycleWorkflows {
    private PrimaryContractCycleWorkflows() {}

    public static PrimaryContractCycleService newPrimaryContractCycleService(PrimaryContractCycleStore store, Clock clock) {
        return new PrimaryContractCycleService(
                store,
                PrimaryContractCycleRules.defaultPrimaryContractCycleValidator(),
                clock,
                new ArrayList<>(),
                PrimaryContractCycleEngines.defaultPrimaryContractCycleEngine());
    }
}
