package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class StrictPolicyBreachWindowWorkflows {
    private StrictPolicyBreachWindowWorkflows() {}

    public static StrictPolicyBreachWindowWorkflow newStrictPolicyBreachWindowWorkflow(StrictPolicyBreachWindowStore store, Clock clock, Registry flags) {
        return new StrictPolicyBreachWindowWorkflow(
                store,
                StrictPolicyBreachWindowRules.defaultStrictPolicyBreachWindowValidator(),
                clock,
                new ArrayList<>(),
                StrictPolicyBreachWindowEngines.defaultStrictPolicyBreachWindowEngine(flags));
    }
}
