package com.acme.finance.fpna.headcountplan.target;

import java.util.List;

/** A rule a scheduled headcount plan metric must pass. Check returns its problems, or none. */
public interface ScheduledHeadcountPlanMetricRule {
    List<String> check(ScheduledHeadcountPlanMetric item);
}
