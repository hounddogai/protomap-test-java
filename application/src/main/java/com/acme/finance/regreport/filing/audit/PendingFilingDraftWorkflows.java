package com.acme.finance.regreport.filing.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingFilingDraftWorkflows {
    private PendingFilingDraftWorkflows() {}

    public static PendingFilingDraftManager newPendingFilingDraftManager(PendingFilingDraftStore store, Clock clock) {
        return new PendingFilingDraftManager(
                store,
                PendingFilingDraftRules.defaultPendingFilingDraftValidator(),
                clock,
                new ArrayList<>());
    }
}
