package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PendingCapitalCallDraftWorkflows {
    private PendingCapitalCallDraftWorkflows() {}

    public static PendingCapitalCallDraftService newPendingCapitalCallDraftService(PendingCapitalCallDraftStore store, Clock clock, Registry flags) {
        return new PendingCapitalCallDraftService(
                store,
                PendingCapitalCallDraftRules.defaultPendingCapitalCallDraftValidator(),
                clock,
                new ArrayList<>(),
                PendingCapitalCallDraftEngines.defaultPendingCapitalCallDraftEngine(flags));
    }
}
