package com.acme.finance.spendctl.spendlimit.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SpendLimitProposalWorkflows {
    private SpendLimitProposalWorkflows() {}

    public static SpendLimitProposalCoordinator newSpendLimitProposalCoordinator(SpendLimitProposalStore store, Clock clock) {
        return new SpendLimitProposalCoordinator(
                store,
                SpendLimitProposalRules.defaultSpendLimitProposalValidator(),
                clock,
                new ArrayList<>(),
                SpendLimitProposalEngines.defaultSpendLimitProposalEngine());
    }
}
