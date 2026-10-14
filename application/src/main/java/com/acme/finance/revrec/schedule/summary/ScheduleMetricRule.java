package com.acme.finance.revrec.schedule.summary;

import java.util.List;

/** A rule a schedule metric must pass. Check returns its problems, or none. */
public interface ScheduleMetricRule {
    List<String> check(ScheduleMetric item);
}
