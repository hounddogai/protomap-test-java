package com.acme.finance.credit.limitbreach.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LimitBreachClaimWorkflows {
    private LimitBreachClaimWorkflows() {}

    public static LimitBreachClaimCoordinator newLimitBreachClaimCoordinator(LimitBreachClaimStore store, Clock clock) {
        return new LimitBreachClaimCoordinator(
                store,
                LimitBreachClaimRules.defaultLimitBreachClaimValidator(),
                clock,
                new ArrayList<>());
    }
}
