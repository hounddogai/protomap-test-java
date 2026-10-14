package com.acme.finance.regreport.filing.metric;

import java.util.List;

/** A rule a adaptive filing schedule must pass. Check returns its problems, or none. */
public interface AdaptiveFilingScheduleRule {
    List<String> check(AdaptiveFilingSchedule item);
}
