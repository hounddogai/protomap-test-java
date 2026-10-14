package com.acme.finance.revrec.schedule.metric;

import java.util.List;

/** A rule a scheduled schedule rule must pass. Check returns its problems, or none. */
public interface ScheduledScheduleRuleRule {
    List<String> check(ScheduledScheduleRule item);
}
