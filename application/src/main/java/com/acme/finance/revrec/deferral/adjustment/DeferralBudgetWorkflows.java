package com.acme.finance.revrec.deferral.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DeferralBudgetWorkflows {
    private DeferralBudgetWorkflows() {}

    public static DeferralBudgetManager newDeferralBudgetManager(DeferralBudgetStore store, Clock clock) {
        return new DeferralBudgetManager(
                store,
                DeferralBudgetRules.defaultDeferralBudgetValidator(),
                clock,
                new ArrayList<>());
    }
}
