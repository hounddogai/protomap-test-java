package com.acme.finance.revrec.schedule.allocation;

import java.util.List;

/** A rule a adaptive schedule assignment must pass. Check returns its problems, or none. */
public interface AdaptiveScheduleAssignmentRule {
    List<String> check(AdaptiveScheduleAssignment item);
}
