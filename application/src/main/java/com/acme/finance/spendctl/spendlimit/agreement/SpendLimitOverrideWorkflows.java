package com.acme.finance.spendctl.spendlimit.agreement;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SpendLimitOverrideWorkflows {
    private SpendLimitOverrideWorkflows() {}

    public static SpendLimitOverrideCoordinator newSpendLimitOverrideCoordinator(SpendLimitOverrideStore store, Clock clock, Registry flags) {
        return new SpendLimitOverrideCoordinator(
                store,
                SpendLimitOverrideRules.defaultSpendLimitOverrideValidator(),
                clock,
                new ArrayList<>(),
                SpendLimitOverrideEngines.defaultSpendLimitOverrideEngine(flags));
    }
}
