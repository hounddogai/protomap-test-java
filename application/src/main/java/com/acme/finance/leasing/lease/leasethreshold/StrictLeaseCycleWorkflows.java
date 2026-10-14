package com.acme.finance.leasing.lease.leasethreshold;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StrictLeaseCycleWorkflows {
    private StrictLeaseCycleWorkflows() {}

    public static StrictLeaseCycleDesk newStrictLeaseCycleDesk(StrictLeaseCycleStore store, Clock clock) {
        return new StrictLeaseCycleDesk(
                store,
                StrictLeaseCycleRules.defaultStrictLeaseCycleValidator(),
                clock,
                new ArrayList<>());
    }
}
