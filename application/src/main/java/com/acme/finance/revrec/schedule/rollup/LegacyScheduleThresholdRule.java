package com.acme.finance.revrec.schedule.rollup;

import java.util.List;

/** A rule a legacy schedule threshold must pass. Check returns its problems, or none. */
public interface LegacyScheduleThresholdRule {
    List<String> check(LegacyScheduleThreshold item);
}
