package com.acme.finance.revrec.contract.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyContractForecastWorkflows {
    private LegacyContractForecastWorkflows() {}

    public static LegacyContractForecastWorkflow newLegacyContractForecastWorkflow(LegacyContractForecastStore store, Clock clock) {
        return new LegacyContractForecastWorkflow(
                store,
                LegacyContractForecastRules.defaultLegacyContractForecastValidator(),
                clock,
                new ArrayList<>());
    }
}
