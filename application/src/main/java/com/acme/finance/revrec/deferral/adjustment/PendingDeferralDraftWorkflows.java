package com.acme.finance.revrec.deferral.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingDeferralDraftWorkflows {
    private PendingDeferralDraftWorkflows() {}

    public static PendingDeferralDraftWorkflow newPendingDeferralDraftWorkflow(PendingDeferralDraftStore store, Clock clock) {
        return new PendingDeferralDraftWorkflow(
                store,
                PendingDeferralDraftRules.defaultPendingDeferralDraftValidator(),
                clock,
                new ArrayList<>());
    }
}
