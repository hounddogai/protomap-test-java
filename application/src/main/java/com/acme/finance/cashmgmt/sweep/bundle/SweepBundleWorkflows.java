package com.acme.finance.cashmgmt.sweep.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SweepBundleWorkflows {
    private SweepBundleWorkflows() {}

    public static SweepBundleService newSweepBundleService(SweepBundleStore store, Clock clock) {
        return new SweepBundleService(store, SweepBundleRules.defaultSweepBundleValidator(), clock, new ArrayList<>());
    }
}
