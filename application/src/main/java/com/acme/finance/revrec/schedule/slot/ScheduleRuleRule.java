package com.acme.finance.revrec.schedule.slot;

import java.util.List;

/** A rule a schedule rule must pass. Check returns its problems, or none. */
public interface ScheduleRuleRule {
    List<String> check(ScheduleRule item);
}
