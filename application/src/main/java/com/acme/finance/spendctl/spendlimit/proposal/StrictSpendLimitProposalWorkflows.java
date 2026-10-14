package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class StrictSpendLimitProposalWorkflows {
    private StrictSpendLimitProposalWorkflows() {}

    public static StrictSpendLimitProposalDesk newStrictSpendLimitProposalDesk(StrictSpendLimitProposalStore store, Clock clock, Registry flags) {
        return new StrictSpendLimitProposalDesk(
                store,
                StrictSpendLimitProposalRules.defaultStrictSpendLimitProposalValidator(),
                clock,
                new ArrayList<>(),
                StrictSpendLimitProposalEngines.defaultStrictSpendLimitProposalEngine(flags));
    }
}
