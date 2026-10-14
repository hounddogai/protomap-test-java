package com.acme.finance.taxops.taxlot.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingTaxLotDraftWorkflows {
    private PendingTaxLotDraftWorkflows() {}

    public static PendingTaxLotDraftWorkflow newPendingTaxLotDraftWorkflow(PendingTaxLotDraftStore store, Clock clock) {
        return new PendingTaxLotDraftWorkflow(
                store,
                PendingTaxLotDraftRules.defaultPendingTaxLotDraftValidator(),
                clock,
                new ArrayList<>(),
                PendingTaxLotDraftEngines.defaultPendingTaxLotDraftEngine());
    }
}
