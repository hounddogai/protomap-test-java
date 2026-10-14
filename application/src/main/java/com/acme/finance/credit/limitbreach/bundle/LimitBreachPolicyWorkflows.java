package com.acme.finance.credit.limitbreach.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LimitBreachPolicyWorkflows {
    private LimitBreachPolicyWorkflows() {}

    public static LimitBreachPolicyManager newLimitBreachPolicyManager(LimitBreachPolicyStore store, Clock clock) {
        return new LimitBreachPolicyManager(
                store,
                LimitBreachPolicyRules.defaultLimitBreachPolicyValidator(),
                clock,
                new ArrayList<>());
    }
}
