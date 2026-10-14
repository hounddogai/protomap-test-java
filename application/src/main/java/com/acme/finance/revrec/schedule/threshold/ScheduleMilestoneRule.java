package com.acme.finance.revrec.schedule.threshold;

import java.util.List;

/** A rule a schedule milestone must pass. Check returns its problems, or none. */
public interface ScheduleMilestoneRule {
    List<String> check(ScheduleMilestone item);
}
