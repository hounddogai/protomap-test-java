package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DeferralDigestWorkflows {
    private DeferralDigestWorkflows() {}

    public static DeferralDigestDesk newDeferralDigestDesk(DeferralDigestStore store, Clock clock, Registry flags) {
        return new DeferralDigestDesk(
                store,
                DeferralDigestRules.defaultDeferralDigestValidator(),
                clock,
                new ArrayList<>(),
                DeferralDigestEngines.defaultDeferralDigestEngine(flags));
    }
}
