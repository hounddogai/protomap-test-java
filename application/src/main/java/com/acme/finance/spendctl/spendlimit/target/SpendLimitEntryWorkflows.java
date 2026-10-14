package com.acme.finance.spendctl.spendlimit.target;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SpendLimitEntryWorkflows {
    private SpendLimitEntryWorkflows() {}

    public static SpendLimitEntryCoordinator newSpendLimitEntryCoordinator(SpendLimitEntryStore store, Clock clock) {
        return new SpendLimitEntryCoordinator(
                store,
                SpendLimitEntryRules.defaultSpendLimitEntryValidator(),
                clock,
                new ArrayList<>());
    }
}
