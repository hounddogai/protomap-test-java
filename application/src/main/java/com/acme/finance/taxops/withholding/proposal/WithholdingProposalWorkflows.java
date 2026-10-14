package com.acme.finance.taxops.withholding.proposal;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class WithholdingProposalWorkflows {
    private WithholdingProposalWorkflows() {}

    public static WithholdingProposalDesk newWithholdingProposalDesk(WithholdingProposalStore store, Clock clock, Registry flags) {
        return new WithholdingProposalDesk(
                store,
                WithholdingProposalRules.defaultWithholdingProposalValidator(),
                clock,
                new ArrayList<>(),
                WithholdingProposalEngines.defaultWithholdingProposalEngine(flags));
    }
}
