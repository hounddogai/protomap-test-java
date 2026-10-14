package com.acme.finance.revrec.schedule.schedulenotice;

import java.util.List;

/** A rule a schedule entry must pass. Check returns its problems, or none. */
public interface ScheduleEntryRule {
    List<String> check(ScheduleEntry item);
}
