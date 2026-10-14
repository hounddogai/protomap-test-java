package com.acme.finance.spendctl.spendlimit.limitexception;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class WeightedSpendLimitProposalWorkflows {
    private WeightedSpendLimitProposalWorkflows() {}

    public static WeightedSpendLimitProposalDesk newWeightedSpendLimitProposalDesk(WeightedSpendLimitProposalStore store, Clock clock, Registry flags) {
        return new WeightedSpendLimitProposalDesk(
                store,
                WeightedSpendLimitProposalRules.defaultWeightedSpendLimitProposalValidator(),
                clock,
                new ArrayList<>(),
                WeightedSpendLimitProposalEngines.defaultWeightedSpendLimitProposalEngine(flags));
    }
}
