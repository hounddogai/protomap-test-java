package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.List;

/** A rule a schedule window must pass. Check returns its problems, or none. */
public interface ScheduleWindowRule {
    List<String> check(ScheduleWindow item);
}
