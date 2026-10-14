package com.acme.finance.cashmgmt.sweep.policy;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PrimarySweepRuleWorkflows {
    private PrimarySweepRuleWorkflows() {}

    public static PrimarySweepRuleDesk newPrimarySweepRuleDesk(PrimarySweepRuleStore store, Clock clock, Registry flags) {
        return new PrimarySweepRuleDesk(
                store,
                PrimarySweepRuleRules.defaultPrimarySweepRuleValidator(),
                clock,
                new ArrayList<>(),
                PrimarySweepRuleEngines.defaultPrimarySweepRuleEngine(flags));
    }
}
