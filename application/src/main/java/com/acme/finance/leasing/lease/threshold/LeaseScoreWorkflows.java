package com.acme.finance.leasing.lease.threshold;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LeaseScoreWorkflows {
    private LeaseScoreWorkflows() {}

    public static LeaseScoreDesk newLeaseScoreDesk(LeaseScoreStore store, Clock clock, Registry flags) {
        return new LeaseScoreDesk(
                store,
                LeaseScoreRules.defaultLeaseScoreValidator(),
                clock,
                new ArrayList<>(),
                LeaseScoreEngines.defaultLeaseScoreEngine(flags));
    }
}
