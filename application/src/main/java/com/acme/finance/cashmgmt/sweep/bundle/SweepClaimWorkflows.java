package com.acme.finance.cashmgmt.sweep.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SweepClaimWorkflows {
    private SweepClaimWorkflows() {}

    public static SweepClaimDesk newSweepClaimDesk(SweepClaimStore store, Clock clock) {
        return new SweepClaimDesk(
                store,
                SweepClaimRules.defaultSweepClaimValidator(),
                clock,
                new ArrayList<>(),
                SweepClaimEngines.defaultSweepClaimEngine());
    }
}
