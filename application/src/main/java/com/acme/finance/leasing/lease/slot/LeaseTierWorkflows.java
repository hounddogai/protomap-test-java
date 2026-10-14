package com.acme.finance.leasing.lease.slot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LeaseTierWorkflows {
    private LeaseTierWorkflows() {}

    public static LeaseTierManager newLeaseTierManager(LeaseTierStore store, Clock clock, Registry flags) {
        return new LeaseTierManager(
                store,
                LeaseTierRules.defaultLeaseTierValidator(),
                clock,
                new ArrayList<>(),
                LeaseTierEngines.defaultLeaseTierEngine(flags));
    }
}
