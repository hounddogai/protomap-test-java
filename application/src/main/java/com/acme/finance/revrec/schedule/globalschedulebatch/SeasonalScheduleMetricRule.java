package com.acme.finance.revrec.schedule.globalschedulebatch;

import java.util.List;

/** A rule a seasonal schedule metric must pass. Check returns its problems, or none. */
public interface SeasonalScheduleMetricRule {
    List<String> check(SeasonalScheduleMetric item);
}
