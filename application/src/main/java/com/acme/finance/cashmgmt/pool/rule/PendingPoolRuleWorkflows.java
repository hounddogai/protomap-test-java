package com.acme.finance.cashmgmt.pool.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingPoolRuleWorkflows {
    private PendingPoolRuleWorkflows() {}

    public static PendingPoolRuleService newPendingPoolRuleService(PendingPoolRuleStore store, Clock clock) {
        return new PendingPoolRuleService(
                store,
                PendingPoolRuleRules.defaultPendingPoolRuleValidator(),
                clock,
                new ArrayList<>());
    }
}
