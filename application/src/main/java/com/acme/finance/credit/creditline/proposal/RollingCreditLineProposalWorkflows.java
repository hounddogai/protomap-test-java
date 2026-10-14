package com.acme.finance.credit.creditline.proposal;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RollingCreditLineProposalWorkflows {
    private RollingCreditLineProposalWorkflows() {}

    public static RollingCreditLineProposalService newRollingCreditLineProposalService(RollingCreditLineProposalStore store, Clock clock, Registry flags) {
        return new RollingCreditLineProposalService(
                store,
                RollingCreditLineProposalRules.defaultRollingCreditLineProposalValidator(),
                clock,
                new ArrayList<>(),
                RollingCreditLineProposalEngines.defaultRollingCreditLineProposalEngine(flags));
    }
}
