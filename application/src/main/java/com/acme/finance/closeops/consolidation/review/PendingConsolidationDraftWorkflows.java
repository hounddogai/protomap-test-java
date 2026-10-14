package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingConsolidationDraftWorkflows {
    private PendingConsolidationDraftWorkflows() {}

    public static PendingConsolidationDraftWorkflow newPendingConsolidationDraftWorkflow(PendingConsolidationDraftStore store, Clock clock) {
        return new PendingConsolidationDraftWorkflow(
                store,
                PendingConsolidationDraftRules.defaultPendingConsolidationDraftValidator(),
                clock,
                new ArrayList<>());
    }
}
