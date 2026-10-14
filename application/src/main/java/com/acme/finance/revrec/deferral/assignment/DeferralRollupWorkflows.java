package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DeferralRollupWorkflows {
    private DeferralRollupWorkflows() {}

    public static DeferralRollupDesk newDeferralRollupDesk(DeferralRollupStore store, Clock clock) {
        return new DeferralRollupDesk(
                store,
                DeferralRollupRules.defaultDeferralRollupValidator(),
                clock,
                new ArrayList<>(),
                DeferralRollupEngines.defaultDeferralRollupEngine());
    }
}
