package com.acme.finance.revrec.schedule.claim;

import java.util.List;

/** A rule a scheduled schedule assignment must pass. Check returns its problems, or none. */
public interface ScheduledScheduleAssignmentRule {
    List<String> check(ScheduledScheduleAssignment item);
}
