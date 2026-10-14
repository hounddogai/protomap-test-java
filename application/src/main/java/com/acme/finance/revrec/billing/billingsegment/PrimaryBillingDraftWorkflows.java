package com.acme.finance.revrec.billing.billingsegment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PrimaryBillingDraftWorkflows {
    private PrimaryBillingDraftWorkflows() {}

    public static PrimaryBillingDraftWorkflow newPrimaryBillingDraftWorkflow(PrimaryBillingDraftStore store, Clock clock) {
        return new PrimaryBillingDraftWorkflow(
                store,
                PrimaryBillingDraftRules.defaultPrimaryBillingDraftValidator(),
                clock,
                new ArrayList<>());
    }
}
