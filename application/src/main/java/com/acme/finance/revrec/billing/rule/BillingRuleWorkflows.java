package com.acme.finance.revrec.billing.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BillingRuleWorkflows {
    private BillingRuleWorkflows() {}

    public static BillingRuleCoordinator newBillingRuleCoordinator(BillingRuleStore store, Clock clock) {
        return new BillingRuleCoordinator(
                store,
                BillingRuleRules.defaultBillingRuleValidator(),
                clock,
                new ArrayList<>());
    }
}
