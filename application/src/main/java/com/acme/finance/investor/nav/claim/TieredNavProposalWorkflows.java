package com.acme.finance.investor.nav.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredNavProposalWorkflows {
    private TieredNavProposalWorkflows() {}

    public static TieredNavProposalWorkflow newTieredNavProposalWorkflow(TieredNavProposalStore store, Clock clock) {
        return new TieredNavProposalWorkflow(
                store,
                TieredNavProposalRules.defaultTieredNavProposalValidator(),
                clock,
                new ArrayList<>());
    }
}
