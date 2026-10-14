package com.acme.finance.investor.capitalcall.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingCapitalCallOverrideWorkflows {
    private PendingCapitalCallOverrideWorkflows() {}

    public static PendingCapitalCallOverrideService newPendingCapitalCallOverrideService(PendingCapitalCallOverrideStore store, Clock clock) {
        return new PendingCapitalCallOverrideService(
                store,
                PendingCapitalCallOverrideRules.defaultPendingCapitalCallOverrideValidator(),
                clock,
                new ArrayList<>());
    }
}
