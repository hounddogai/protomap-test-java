package com.acme.finance.spendctl.spendlimit.limitpreference;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SpendLimitScoreWorkflows {
    private SpendLimitScoreWorkflows() {}

    public static SpendLimitScoreService newSpendLimitScoreService(SpendLimitScoreStore store, Clock clock, Registry flags) {
        return new SpendLimitScoreService(
                store,
                SpendLimitScoreRules.defaultSpendLimitScoreValidator(),
                clock,
                new ArrayList<>(),
                SpendLimitScoreEngines.defaultSpendLimitScoreEngine(flags));
    }
}
