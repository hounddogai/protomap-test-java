package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduledPolicyBreachRuleWorkflows {
    private ScheduledPolicyBreachRuleWorkflows() {}

    public static ScheduledPolicyBreachRuleDesk newScheduledPolicyBreachRuleDesk(ScheduledPolicyBreachRuleStore store, Clock clock) {
        return new ScheduledPolicyBreachRuleDesk(
                store,
                ScheduledPolicyBreachRuleRules.defaultScheduledPolicyBreachRuleValidator(),
                clock,
                new ArrayList<>());
    }
}
