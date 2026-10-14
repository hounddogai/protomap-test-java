package com.acme.finance.cashmgmt.sweep.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SweepRuleWorkflows {
    private SweepRuleWorkflows() {}

    public static SweepRuleManager newSweepRuleManager(SweepRuleStore store, Clock clock) {
        return new SweepRuleManager(store, SweepRuleRules.defaultSweepRuleValidator(), clock, new ArrayList<>());
    }
}
