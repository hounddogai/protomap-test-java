package com.acme.finance.revrec.schedule.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduleRuleWorkflows {
    private ScheduleRuleWorkflows() {}

    public static ScheduleRuleCoordinator newScheduleRuleCoordinator(ScheduleRuleStore store, Clock clock) {
        return new ScheduleRuleCoordinator(
                store,
                ScheduleRuleRules.defaultScheduleRuleValidator(),
                clock,
                new ArrayList<>(),
                ScheduleRuleEngines.defaultScheduleRuleEngine());
    }
}
