package com.acme.finance.credit.limitbreach.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LimitBreachDigestWorkflows {
    private LimitBreachDigestWorkflows() {}

    public static LimitBreachDigestManager newLimitBreachDigestManager(LimitBreachDigestStore store, Clock clock) {
        return new LimitBreachDigestManager(
                store,
                LimitBreachDigestRules.defaultLimitBreachDigestValidator(),
                clock,
                new ArrayList<>());
    }
}
