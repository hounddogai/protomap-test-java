package com.acme.finance.spendctl.spendlimit.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SpendLimitDraftWorkflows {
    private SpendLimitDraftWorkflows() {}

    public static SpendLimitDraftManager newSpendLimitDraftManager(SpendLimitDraftStore store, Clock clock) {
        return new SpendLimitDraftManager(
                store,
                SpendLimitDraftRules.defaultSpendLimitDraftValidator(),
                clock,
                new ArrayList<>());
    }
}
