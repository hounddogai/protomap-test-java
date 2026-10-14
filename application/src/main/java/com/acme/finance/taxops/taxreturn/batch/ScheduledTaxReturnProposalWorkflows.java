package com.acme.finance.taxops.taxreturn.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduledTaxReturnProposalWorkflows {
    private ScheduledTaxReturnProposalWorkflows() {}

    public static ScheduledTaxReturnProposalCoordinator newScheduledTaxReturnProposalCoordinator(ScheduledTaxReturnProposalStore store, Clock clock) {
        return new ScheduledTaxReturnProposalCoordinator(
                store,
                ScheduledTaxReturnProposalRules.defaultScheduledTaxReturnProposalValidator(),
                clock,
                new ArrayList<>(),
                ScheduledTaxReturnProposalEngines.defaultScheduledTaxReturnProposalEngine());
    }
}
