package com.acme.finance.revrec.schedule.defaultschedulenotice;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SeasonalScheduleRuleWorkflows {
    private SeasonalScheduleRuleWorkflows() {}

    public static SeasonalScheduleRuleWorkflow newSeasonalScheduleRuleWorkflow(SeasonalScheduleRuleStore store, Clock clock) {
        return new SeasonalScheduleRuleWorkflow(
                store,
                SeasonalScheduleRuleRules.defaultSeasonalScheduleRuleValidator(),
                clock,
                new ArrayList<>());
    }
}
