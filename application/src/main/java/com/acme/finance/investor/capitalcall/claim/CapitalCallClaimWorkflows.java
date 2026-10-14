package com.acme.finance.investor.capitalcall.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CapitalCallClaimWorkflows {
    private CapitalCallClaimWorkflows() {}

    public static CapitalCallClaimDesk newCapitalCallClaimDesk(CapitalCallClaimStore store, Clock clock) {
        return new CapitalCallClaimDesk(
                store,
                CapitalCallClaimRules.defaultCapitalCallClaimValidator(),
                clock,
                new ArrayList<>(),
                CapitalCallClaimEngines.defaultCapitalCallClaimEngine());
    }
}
