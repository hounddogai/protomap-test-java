package com.acme.finance.revrec.schedule.schedulenotice;

import java.util.List;

/** A rule a schedule policy must pass. Check returns its problems, or none. */
public interface SchedulePolicyRule {
    List<String> check(SchedulePolicy item);
}
