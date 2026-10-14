package com.acme.finance.leasing.lease.agreement;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LeaseDraftWorkflows {
    private LeaseDraftWorkflows() {}

    public static LeaseDraftManager newLeaseDraftManager(LeaseDraftStore store, Clock clock, Registry flags) {
        return new LeaseDraftManager(
                store,
                LeaseDraftRules.defaultLeaseDraftValidator(),
                clock,
                new ArrayList<>(),
                LeaseDraftEngines.defaultLeaseDraftEngine(flags));
    }
}
