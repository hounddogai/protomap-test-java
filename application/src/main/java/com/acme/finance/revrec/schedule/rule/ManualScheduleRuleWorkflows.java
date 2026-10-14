package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ManualScheduleRuleWorkflows {
    private ManualScheduleRuleWorkflows() {}

    public static ManualScheduleRuleDesk newManualScheduleRuleDesk(ManualScheduleRuleStore store, Clock clock, Registry flags) {
        return new ManualScheduleRuleDesk(
                store,
                ManualScheduleRuleRules.defaultManualScheduleRuleValidator(),
                clock,
                new ArrayList<>(),
                ManualScheduleRuleEngines.defaultManualScheduleRuleEngine(flags));
    }
}
