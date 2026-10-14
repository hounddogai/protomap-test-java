package com.acme.finance.spendctl.spendlimit.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalSpendLimitOverrideWorkflows {
    private GlobalSpendLimitOverrideWorkflows() {}

    public static GlobalSpendLimitOverrideCoordinator newGlobalSpendLimitOverrideCoordinator(GlobalSpendLimitOverrideStore store, Clock clock) {
        return new GlobalSpendLimitOverrideCoordinator(
                store,
                GlobalSpendLimitOverrideRules.defaultGlobalSpendLimitOverrideValidator(),
                clock,
                new ArrayList<>());
    }
}
