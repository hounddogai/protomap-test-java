package com.acme.finance.credit.limitbreach.request;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LimitBreachRuleWorkflows {
    private LimitBreachRuleWorkflows() {}

    public static LimitBreachRuleWorkflow newLimitBreachRuleWorkflow(LimitBreachRuleStore store, Clock clock, Registry flags) {
        return new LimitBreachRuleWorkflow(
                store,
                LimitBreachRuleRules.defaultLimitBreachRuleValidator(),
                clock,
                new ArrayList<>(),
                LimitBreachRuleEngines.defaultLimitBreachRuleEngine(flags));
    }
}
