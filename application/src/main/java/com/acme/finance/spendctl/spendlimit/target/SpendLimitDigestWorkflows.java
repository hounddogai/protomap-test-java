package com.acme.finance.spendctl.spendlimit.target;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SpendLimitDigestWorkflows {
    private SpendLimitDigestWorkflows() {}

    public static SpendLimitDigestManager newSpendLimitDigestManager(SpendLimitDigestStore store, Clock clock) {
        return new SpendLimitDigestManager(
                store,
                SpendLimitDigestRules.defaultSpendLimitDigestValidator(),
                clock,
                new ArrayList<>(),
                SpendLimitDigestEngines.defaultSpendLimitDigestEngine());
    }
}
