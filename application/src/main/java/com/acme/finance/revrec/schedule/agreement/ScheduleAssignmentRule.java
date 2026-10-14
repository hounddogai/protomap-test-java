package com.acme.finance.revrec.schedule.agreement;

import java.util.List;

/** A rule a schedule assignment must pass. Check returns its problems, or none. */
public interface ScheduleAssignmentRule {
    List<String> check(ScheduleAssignment item);
}
