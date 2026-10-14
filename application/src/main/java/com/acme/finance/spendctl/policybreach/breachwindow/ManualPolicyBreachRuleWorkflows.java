package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ManualPolicyBreachRuleWorkflows {
    private ManualPolicyBreachRuleWorkflows() {}

    public static ManualPolicyBreachRuleService newManualPolicyBreachRuleService(ManualPolicyBreachRuleStore store, Clock clock, Registry flags) {
        return new ManualPolicyBreachRuleService(
                store,
                ManualPolicyBreachRuleRules.defaultManualPolicyBreachRuleValidator(),
                clock,
                new ArrayList<>(),
                ManualPolicyBreachRuleEngines.defaultManualPolicyBreachRuleEngine(flags));
    }
}
