package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduleTierWorkflows {
    private ScheduleTierWorkflows() {}

    public static ScheduleTierManager newScheduleTierManager(ScheduleTierStore store, Clock clock, Registry flags) {
        return new ScheduleTierManager(
                store,
                ScheduleTierRules.defaultScheduleTierValidator(),
                clock,
                new ArrayList<>(),
                ScheduleTierEngines.defaultScheduleTierEngine(flags));
    }
}
