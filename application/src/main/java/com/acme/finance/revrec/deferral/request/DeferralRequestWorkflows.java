package com.acme.finance.revrec.deferral.request;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DeferralRequestWorkflows {
    private DeferralRequestWorkflows() {}

    public static DeferralRequestDesk newDeferralRequestDesk(DeferralRequestStore store, Clock clock) {
        return new DeferralRequestDesk(
                store,
                DeferralRequestRules.defaultDeferralRequestValidator(),
                clock,
                new ArrayList<>(),
                DeferralRequestEngines.defaultDeferralRequestEngine());
    }
}
