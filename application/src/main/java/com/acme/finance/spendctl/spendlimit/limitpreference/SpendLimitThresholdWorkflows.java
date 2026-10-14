package com.acme.finance.spendctl.spendlimit.limitpreference;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SpendLimitThresholdWorkflows {
    private SpendLimitThresholdWorkflows() {}

    public static SpendLimitThresholdDesk newSpendLimitThresholdDesk(SpendLimitThresholdStore store, Clock clock) {
        return new SpendLimitThresholdDesk(
                store,
                SpendLimitThresholdRules.defaultSpendLimitThresholdValidator(),
                clock,
                new ArrayList<>());
    }
}
