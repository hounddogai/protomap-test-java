package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.List;

/** A rule a scheduled spend limit milestone must pass. Check returns its problems, or none. */
public interface ScheduledSpendLimitMilestoneRule {
    List<String> check(ScheduledSpendLimitMilestone item);
}
