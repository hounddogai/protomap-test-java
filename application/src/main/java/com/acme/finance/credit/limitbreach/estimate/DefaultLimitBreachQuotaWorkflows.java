package com.acme.finance.credit.limitbreach.estimate;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DefaultLimitBreachQuotaWorkflows {
    private DefaultLimitBreachQuotaWorkflows() {}

    public static DefaultLimitBreachQuotaManager newDefaultLimitBreachQuotaManager(DefaultLimitBreachQuotaStore store, Clock clock, Registry flags) {
        return new DefaultLimitBreachQuotaManager(
                store,
                DefaultLimitBreachQuotaRules.defaultDefaultLimitBreachQuotaValidator(),
                clock,
                new ArrayList<>(),
                DefaultLimitBreachQuotaEngines.defaultDefaultLimitBreachQuotaEngine(flags));
    }
}
