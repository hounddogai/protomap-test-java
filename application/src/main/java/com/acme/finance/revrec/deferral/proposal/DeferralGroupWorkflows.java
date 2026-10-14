package com.acme.finance.revrec.deferral.proposal;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DeferralGroupWorkflows {
    private DeferralGroupWorkflows() {}

    public static DeferralGroupDesk newDeferralGroupDesk(DeferralGroupStore store, Clock clock, Registry flags) {
        return new DeferralGroupDesk(
                store,
                DeferralGroupRules.defaultDeferralGroupValidator(),
                clock,
                new ArrayList<>(),
                DeferralGroupEngines.defaultDeferralGroupEngine(flags));
    }
}
