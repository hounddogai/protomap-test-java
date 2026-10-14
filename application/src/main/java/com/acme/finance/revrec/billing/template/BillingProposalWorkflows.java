package com.acme.finance.revrec.billing.template;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BillingProposalWorkflows {
    private BillingProposalWorkflows() {}

    public static BillingProposalCoordinator newBillingProposalCoordinator(BillingProposalStore store, Clock clock) {
        return new BillingProposalCoordinator(
                store,
                BillingProposalRules.defaultBillingProposalValidator(),
                clock,
                new ArrayList<>());
    }
}
