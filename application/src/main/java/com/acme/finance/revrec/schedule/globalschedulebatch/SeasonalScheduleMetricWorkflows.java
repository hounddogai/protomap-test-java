package com.acme.finance.revrec.schedule.globalschedulebatch;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SeasonalScheduleMetricWorkflows {
    private SeasonalScheduleMetricWorkflows() {}

    public static SeasonalScheduleMetricDesk newSeasonalScheduleMetricDesk(SeasonalScheduleMetricStore store, Clock clock) {
        return new SeasonalScheduleMetricDesk(
                store,
                SeasonalScheduleMetricRules.defaultSeasonalScheduleMetricValidator(),
                clock,
                new ArrayList<>());
    }
}
