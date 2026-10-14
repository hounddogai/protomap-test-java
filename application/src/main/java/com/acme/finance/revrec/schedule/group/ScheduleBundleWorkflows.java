package com.acme.finance.revrec.schedule.group;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduleBundleWorkflows {
    private ScheduleBundleWorkflows() {}

    public static ScheduleBundleDesk newScheduleBundleDesk(ScheduleBundleStore store, Clock clock, Registry flags) {
        return new ScheduleBundleDesk(
                store,
                ScheduleBundleRules.defaultScheduleBundleValidator(),
                clock,
                new ArrayList<>(),
                ScheduleBundleEngines.defaultScheduleBundleEngine(flags));
    }
}
