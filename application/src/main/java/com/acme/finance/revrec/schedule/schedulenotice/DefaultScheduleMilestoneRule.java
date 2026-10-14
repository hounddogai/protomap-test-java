package com.acme.finance.revrec.schedule.schedulenotice;

import java.util.List;

/** A rule a default schedule milestone must pass. Check returns its problems, or none. */
public interface DefaultScheduleMilestoneRule {
    List<String> check(DefaultScheduleMilestone item);
}
