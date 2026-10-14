package com.acme.finance.credit.limitbreach.metric;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ManualLimitBreachGroupWorkflows {
    private ManualLimitBreachGroupWorkflows() {}

    public static ManualLimitBreachGroupWorkflow newManualLimitBreachGroupWorkflow(ManualLimitBreachGroupStore store, Clock clock, Registry flags) {
        return new ManualLimitBreachGroupWorkflow(
                store,
                ManualLimitBreachGroupRules.defaultManualLimitBreachGroupValidator(),
                clock,
                new ArrayList<>(),
                ManualLimitBreachGroupEngines.defaultManualLimitBreachGroupEngine(flags));
    }
}
