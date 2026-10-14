package com.acme.finance.revrec.contract.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BatchedContractForecastWorkflows {
    private BatchedContractForecastWorkflows() {}

    public static BatchedContractForecastCoordinator newBatchedContractForecastCoordinator(BatchedContractForecastStore store, Clock clock) {
        return new BatchedContractForecastCoordinator(
                store,
                BatchedContractForecastRules.defaultBatchedContractForecastValidator(),
                clock,
                new ArrayList<>(),
                BatchedContractForecastEngines.defaultBatchedContractForecastEngine());
    }
}
