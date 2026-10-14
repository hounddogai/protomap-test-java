package com.acme.finance.revrec.contract.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ContractForecastWorkflows {
    private ContractForecastWorkflows() {}

    public static ContractForecastService newContractForecastService(ContractForecastStore store, Clock clock) {
        return new ContractForecastService(
                store,
                ContractForecastRules.defaultContractForecastValidator(),
                clock,
                new ArrayList<>(),
                ContractForecastEngines.defaultContractForecastEngine());
    }
}
