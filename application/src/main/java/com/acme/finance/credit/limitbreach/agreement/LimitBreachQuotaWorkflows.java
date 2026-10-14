package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LimitBreachQuotaWorkflows {
    private LimitBreachQuotaWorkflows() {}

    public static LimitBreachQuotaWorkflow newLimitBreachQuotaWorkflow(LimitBreachQuotaStore store, Clock clock, Registry flags) {
        return new LimitBreachQuotaWorkflow(
                store,
                LimitBreachQuotaRules.defaultLimitBreachQuotaValidator(),
                clock,
                new ArrayList<>(),
                LimitBreachQuotaEngines.defaultLimitBreachQuotaEngine(flags));
    }
}
