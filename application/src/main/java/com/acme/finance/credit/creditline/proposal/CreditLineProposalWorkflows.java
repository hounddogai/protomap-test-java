package com.acme.finance.credit.creditline.proposal;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CreditLineProposalWorkflows {
    private CreditLineProposalWorkflows() {}

    public static CreditLineProposalWorkflow newCreditLineProposalWorkflow(CreditLineProposalStore store, Clock clock, Registry flags) {
        return new CreditLineProposalWorkflow(
                store,
                CreditLineProposalRules.defaultCreditLineProposalValidator(),
                clock,
                new ArrayList<>(),
                CreditLineProposalEngines.defaultCreditLineProposalEngine(flags));
    }
}
